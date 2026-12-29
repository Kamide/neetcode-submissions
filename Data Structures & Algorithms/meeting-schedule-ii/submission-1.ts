type Interval_ = {
  start: number
  end: number
}

function startOf(interval: Interval_) {
  return interval.start
}

function endOf(interval: Interval_) {
  return interval.end
}

function ascending(a: number, b: number) {
  return a - b
}

class Solution {
  minMeetingRooms(intervals: Interval_[]): number {
    if (intervals.length === 0)
      return 0

    let starts = intervals.map(startOf).sort(ascending)
    let ends = intervals.map(endOf).sort(ascending)

    let rooms = 0

    for (let start = 0, end = 0; start < starts.length; start += 1)
      if (starts[start] >= ends[end])
        end += 1
      else
        rooms += 1

    return rooms
  }
}
