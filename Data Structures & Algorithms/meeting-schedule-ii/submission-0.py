from dataclasses import dataclass
from heapq import heappop as heap_pop, heappush as heap_push


@dataclass
class Interval:
    start: int
    end: int

    def start_of(self: Interval) -> int:
        return self.start


class Solution:
    def minMeetingRooms(self, intervals: list[Interval]) -> int:
        if not intervals:
            return 0

        intervals.sort(key=Interval.start_of)

        rooms: list[int] = []

        for interval in intervals:
            if rooms and rooms[0] <= interval.start:
                heap_pop(rooms)

            heap_push(rooms, interval.end)

        return len(rooms)
