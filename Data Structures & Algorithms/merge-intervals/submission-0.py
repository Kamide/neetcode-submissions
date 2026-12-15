from typing import NamedTuple, Iterable


class Interval(NamedTuple):
    start: int
    end: int

    @staticmethod
    def start_of(interval: Interval) -> int:
        return interval.start

    def overlaps(self, other: Interval) -> bool:
        return self.start <= other.end and other.start <= self.end

    def merge(self, other: Interval) -> Interval:
        return Interval(
            start=min(self.start, other.start),
            end=max(self.end, other.end),
        )

    def to_list(self) -> list[int]:
        return [self.start, self.end]

    @staticmethod
    def sort_and_merge(intervals: Iterable[Interval]) -> list[Interval]:
        ordered = sorted(intervals, key=Interval.start_of)

        if not ordered:
            return []

        iterator = iter(ordered)
        merged = [next(iterator)]

        for current in iterator:
            previous = merged[-1]

            if previous.overlaps(current):
                merged[-1] = previous.merge(current)
            else:
                merged.append(current)

        return merged


class Solution:
    def merge(self, intervals: list[list[int]]) -> list[list[int]]:
        return [
            interval.to_list()
            for interval in Interval.sort_and_merge(
                (
                    Interval(*interval)
                    for interval in intervals
                ),
            )
        ]
