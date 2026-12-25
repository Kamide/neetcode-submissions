function* rangeTo(start: number, end: number) {
  for (let index = start; index <= end; index += 1)
    yield index
}

function* downTo(start: number, end: number) {
  for (let index = start; index >= end; index -= 1)
    yield index
}

function* perimeter(top: number, bottom: number, left: number, right: number): Generator<[row: number, column: number]> {
  for (const column of rangeTo(left, right))
    yield [top, column]

  for (const row of rangeTo(top + 1, bottom))
    yield [row, right]

  if (bottom > top)
    for (const column of downTo(right - 1, left))
      yield [bottom, column]

  if (left < right)
    for (const row of downTo(bottom - 1, top + 1))
      yield [row, left]
}

function* spiralOrder<T>(matrix: T[][]): Generator<T> {
  const rows = matrix.length
  const columns = matrix[0].length

  for (const layer of rangeTo(0, Math.ceil(Math.min(rows, columns) / 2) - 1))
    for (const [row, column] of perimeter(layer, rows - layer - 1, layer, columns - layer - 1))
      yield matrix[row][column]
}

class Solution {
  spiralOrder(matrix: number[][]): number[] {
    if (matrix.length === 0)
      return []

    return [...spiralOrder(matrix)]
  }
}
