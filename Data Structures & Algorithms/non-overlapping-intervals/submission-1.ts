type Interval = [start: number, end: number]

const START = 0
const END = 1

function byEndAscending(a: Interval, b: Interval): number {
  return a[END] - b[END]
}

class Solution {
  eraseOverlapIntervals(intervals: Interval[]): number {
    let overlaps = 0
    let previousEnd = -Infinity

    for (const interval of intervals.sort(byEndAscending)) {
      if (interval[START] < previousEnd) {
        overlaps += 1
      } else {
        previousEnd = interval[END]
      }
    }

    return overlaps
  }
}
