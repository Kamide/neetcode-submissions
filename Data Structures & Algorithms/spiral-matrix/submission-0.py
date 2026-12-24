from enum import Enum
from typing import NamedTuple, Generator


class Vector(NamedTuple):
    row: int
    column: int

    def offset(self, other: Vector) -> Vector:
        return Vector(self.row + other.row, self.column + other.column)


class Direction(Enum):
    RIGHT = Vector(0, 1)
    DOWN = Vector(1, 0)
    LEFT = Vector(0, -1)
    UP = Vector(-1, 0)

    def clockwise(self) -> Direction:
        match self:
            case Direction.RIGHT:
                return Direction.DOWN
            case Direction.DOWN:
                return Direction.LEFT
            case Direction.LEFT:
                return Direction.UP
            case Direction.UP:
                return Direction.RIGHT


def spiral_order[T](matrix: list[list[T]]) -> Generator[T]:
    rows = len(matrix)
    if rows == 0:
        return

    columns = len(matrix[0])
    if columns == 0:
        return

    cursor = Vector(0, 0)
    visited = set[Vector]()
    direction = Direction.RIGHT

    for _ in range(rows * columns):
        yield matrix[cursor.row][cursor.column]

        visited.add(cursor)
        next_cursor = cursor.offset(direction.value)

        out_of_bounds = not (
            0 <= next_cursor.row < rows and
            0 <= next_cursor.column < columns
        )

        if out_of_bounds or next_cursor in visited:
            direction = direction.clockwise()
            next_cursor = cursor.offset(direction.value)

        cursor = next_cursor


class Solution:
    def spiralOrder(self, matrix: list[list[int]]) -> list[int]:
        return list(spiral_order(matrix))
