START = 0
END = 1


def end_of(interval: list[int]) -> int:
    return interval[END]


class Solution:
    def eraseOverlapIntervals(self, intervals: list[list[int]]) -> int:
        if len(intervals) <= 1:
            return 0

        intervals.sort(key=end_of)

        overlaps = 0
        previous_end = intervals[0][END]

        for index in range(1, len(intervals)):
            interval = intervals[index]

            if interval[START] < previous_end:
                overlaps += 1
            else:
                previous_end = interval[END]

        return overlaps
