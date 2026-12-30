from dataclasses import dataclass
from enum import Enum
from typing import NamedTuple


class Position(NamedTuple):
    row: int
    column: int

    def offset(self, other: Position) -> Position:
        return Position(self.row + other.row, self.column + other.column)


class Direction(Enum):
    UP = Position(-1, 0)
    DOWN = Position(1, 0)
    LEFT = Position(0, -1)
    RIGHT = Position(0, 1)


@dataclass
class Grid:
    board: list[list[str]]

    @property
    def height(self) -> int:
        return len(self.board)

    @property
    def width(self) -> int:
        return len(self.board[0])

    def in_bounds(self, position: Position) -> bool:
        return 0 <= position.row < self.height and 0 <= position.column < self.width

    def letter_at(self, position: Position) -> str:
        return self.board[position.row][position.column]

    def has_word(self, word: str) -> bool:
        visited = set[Position]()

        def search(position: Position, index: int) -> bool:
            if index == len(word):
                return True

            if (
                not self.in_bounds(position)
                or position in visited
                or self.letter_at(position) != word[index]
            ):
                return False

            visited.add(position)

            found = any(
                search(position.offset(direction.value), index + 1)
                for direction in Direction
            )

            visited.remove(position)

            return found

        return any(
            search(Position(row, column), 0)
            for row in range(self.height)
            for column in range(self.width)
        )


class Solution:
    def exist(self, board: list[list[str]], word: str) -> bool:
        return Grid(board).has_word(word)
