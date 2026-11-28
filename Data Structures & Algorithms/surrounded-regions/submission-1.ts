function* range(length: number): Generator<number, void, void> {
  for (let index = 0; index < length; index += 1) {
    yield index
  }
}

class Point {
  constructor(
    public readonly row: number,
    public readonly column: number,
  ) {
  }

  offset(delta: Point): Point {
    return new Point(this.row + delta.row, this.column + delta.column)
  }
}

class RowMajorMatrix<T> {
  constructor(public readonly raw: T[][]) {
  }

  get rows(): number {
    return this.raw.length
  }

  get columns(): number {
    return this.raw.at(0)?.length ?? 0
  }

  contains(point: Point): boolean {
    return (
      point.row >= 0 &&
      point.row < this.rows &&
      point.column >= 0 &&
      point.column < this.columns
    )
  }

  get(point: Point): T {
    return this.raw[point.row][point.column]
  }

  set(point: Point, value: T): void {
    this.raw[point.row][point.column] = value
  }
}

const Cell = {
  OPEN: "O",
  CLOSED: "X",
  PRESERVED: "#",
} as const

const DIRECTIONS: readonly Point[] = [
  new Point(-1, 0),
  new Point(1, 0),
  new Point(0, -1),
  new Point(0, 1),
]

class Solution {
  solve(board: string[][]): void {
    const grid = new RowMajorMatrix(board)

    function preserve(point: Point): void {
      if (grid.contains(point) && grid.get(point) === Cell.OPEN) {
        grid.set(point, Cell.PRESERVED)

        for (const delta of DIRECTIONS) {
          const neighbor = point.offset(delta)

          preserve(neighbor)
        }
      }
    }

    for (const row of range(grid.rows)) {
      preserve(new Point(row, 0))
      preserve(new Point(row, grid.columns - 1))
    }

    for (const column of range(grid.columns)) {
      preserve(new Point(0, column))
      preserve(new Point(grid.rows - 1, column))
    }

    for (const row of range(grid.rows)) {
      for (const column of range(grid.columns)) {
        const point = new Point(row, column)

        switch (grid.get(point)) {
          case Cell.PRESERVED:
            grid.set(point, Cell.OPEN)
            break
          case Cell.OPEN:
            grid.set(point, Cell.CLOSED)
            break
        }
      }
    }
  }
}
