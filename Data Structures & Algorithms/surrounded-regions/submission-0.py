from dataclasses import dataclass
from enum import StrEnum
from typing import NamedTuple


class Point(NamedTuple):
    row: int
    column: int

    def offset(self, delta: Point) -> Point:
        return Point(self.row + delta.row, self.column + delta.column)


@dataclass
class RowMajorMatrix[T]:
    raw: list[list[T]]

    @property
    def rows(self) -> int:
        return len(self.raw)

    @property
    def columns(self) -> int:
        return len(self.raw[0]) if self.raw else 0

    def contains(self, point: Point) -> bool:
        return 0 <= point.row < self.rows and 0 <= point.column < self.columns

    def get(self, point: Point) -> T:
        return self.raw[point.row][point.column]

    def set(self, point: Point, value: T) -> None:
        self.raw[point.row][point.column] = value


class Cell(StrEnum):
    OPEN = "O"
    CLOSED = "X"
    PRESERVED = "#"


DIRECTIONS = (
    Point(-1, 0),
    Point(1, 0),
    Point(0, -1),
    Point(0, 1),
)


class Solution:
    def solve(self, board: list[list[str]]) -> None:
        grid = RowMajorMatrix[Cell](board)

        def preserve(point: Point) -> None:
            if grid.contains(point) and grid.get(point) == Cell.OPEN:
                grid.set(point, Cell.PRESERVED)

                for delta in DIRECTIONS:
                    neighbor = point.offset(delta)

                    if grid.contains(neighbor) and grid.get(neighbor) == Cell.OPEN:
                        preserve(neighbor)

        for row in range(grid.rows):
            preserve(Point(row, 0))
            preserve(Point(row, grid.columns - 1))

        for column in range(grid.columns):
            preserve(Point(0, column))
            preserve(Point(grid.rows - 1, column))

        for row in range(grid.rows):
            for column in range(grid.columns):
                point = Point(row, column)

                match grid.get(point):
                    case Cell.PRESERVED:
                        grid.set(point, Cell.OPEN)
                    case Cell.OPEN:
                        grid.set(point, Cell.CLOSED)
