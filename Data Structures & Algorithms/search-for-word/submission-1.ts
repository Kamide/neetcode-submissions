type HashCode = number

class Position {
  constructor(
    public readonly row: number,
    public readonly column: number,
  ) {
  }

  hashCode(width: number): HashCode {
    return width * this.row + this.column
  }

  offset(other: Position): Position {
    return new Position(this.row + other.row, this.column + other.column)
  }
}

const DIRECTIONS: readonly Position[] = [
  new Position(-1, 0),
  new Position(1, 0),
  new Position(0, -1),
  new Position(0, 1),
]

function* range(end: number): Generator<number> {
  for (let index = 0; index < end; index++)
    yield index
}

class Grid {
  constructor(private readonly board: string[][]) {
  }

  get height(): number {
    return this.board.length
  }

  get width(): number {
    return this.board[0].length
  }

  inBounds(position: Position): boolean {
    return 0 <= position.row && position.row < this.height && 0 <= position.column && position.column < this.width
  }

  letterAt(position: Position): string {
    return this.board[position.row][position.column]
  }

  hasWord(word: string): boolean {
    const visited = new Set<HashCode>()

    const search = (position: Position, index: number): boolean => {
      if (index === word.length)
        return true

      if (!this.inBounds(position))
        return false

      const hashCode = position.hashCode(this.width)

      if (visited.has(hashCode) || this.letterAt(position) !== word[index])
        return false

      visited.add(hashCode)

      let found = false

      for (const direction of DIRECTIONS)
        if (search(position.offset(direction), index + 1)) {
          found = true
          break
        }

      visited.delete(hashCode)

      return found
    }

    for (const row of range(this.height))
      for (const column of range(this.width))
        if (search(new Position(row, column), 0))
          return true

    return false
  }
}

class Solution {
  exist(board: string[][], word: string): boolean {
    return new Grid(board).hasWord(word)
  }
}
