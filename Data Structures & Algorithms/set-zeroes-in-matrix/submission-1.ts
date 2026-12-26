function* range(end: number) {
  for (let index = 0; index < end; index += 1)
    yield index
}

class Solution {
  setZeroes(matrix: number[][]): void {
    let rowLen = matrix.length

    if (rowLen === 0)
      return

    let zeroRows = new Set((function* () {
      for (let r of range(rowLen))
        if (matrix[r].includes(0))
          yield r
    })())

    let colLen = matrix[0].length

    let zeroCols = new Set((function* () {
      for (let c of range(colLen))
        for (let r of range(rowLen))
          if (matrix[r][c] === 0) {
            yield c
            break
          }
    })())

    for (let r of range(rowLen))
      for (let c of range(colLen))
        if (zeroRows.has(r) || zeroCols.has(c))
          matrix[r][c] = 0
  }
}
