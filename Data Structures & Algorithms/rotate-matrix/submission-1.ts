function transpose<T>(matrix: T[][]): void {
  for (let row = 0; row < matrix.length; row += 1) {
    for (let column = row + 1; column < matrix[row].length; column += 1) {
      ;[
        matrix[row][column], // A
        matrix[column][row], // B
      ] = [
        matrix[column][row], // B
        matrix[row][column], // A
      ]
    }
  }
}

function flipRows<T>(matrix: T[][]): void {
  for (const row of matrix) {
    row.reverse()
  }
}

class Solution {
  rotate(matrix: number[][]): void {
    transpose(matrix)
    flipRows(matrix)
  }
}
