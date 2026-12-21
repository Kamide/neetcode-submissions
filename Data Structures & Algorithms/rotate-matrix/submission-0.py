def transpose(matrix: list[list[int]]) -> None:
    rows = len(matrix)

    for row in range(rows):
        for column in range(row + 1, rows):
            (
                matrix[row][column],
                matrix[column][row],
            ) = (
                matrix[column][row],
                matrix[row][column],
            )


def flip_rows(matrix: list[list[int]]) -> None:
    for row in matrix:
        row.reverse()


class Solution:
    def rotate(self, matrix: list[list[int]]) -> None:
        transpose(matrix)
        flip_rows(matrix)
