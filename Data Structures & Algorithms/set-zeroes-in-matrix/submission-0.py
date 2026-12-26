class Solution:
    def setZeroes(self, matrix: list[list[int]]) -> None:
        if not matrix:
            return

        row_len = len(matrix)
        col_len = len(matrix[0])

        zero_rows = {
            r
            for r in range(row_len)
            if 0 in matrix[r]
        }

        zero_cols = {
            c
            for c in range(col_len)
            if any(row[c] == 0 for row in matrix)
        }

        for r in range(row_len):
            for c in range(col_len):
                if r in zero_rows or c in zero_cols:
                    matrix[r][c] = 0
