type IntervalTuple = [start: number, end: number];

const START = 0
const END = 1

class Interval {
  constructor(
    public start: number,
    public end: number,
  ) {
  }

  static fromTuple(tuple: IntervalTuple) {
    return new Interval(tuple[START], tuple[END])
  }

  static byStartAscending(a: Interval, b: Interval) {
    return a.start - b.start
  }

  overlaps(other: Interval): boolean {
    return this.start <= other.end && other.start <= this.end
  }

  merge(other: Interval): void {
    this.start = Math.min(this.start, other.start)
    this.end = Math.max(this.end, other.end)
  }

  static toTuple(interval: Interval): IntervalTuple {
    return [interval.start, interval.end]
  }
}

class Solution {
  merge(intervals: IntervalTuple[]): IntervalTuple[] {
    if (intervals.length === 0) {
      return []
    }

    const sorted = intervals.map(Interval.fromTuple).sort(Interval.byStartAscending)
    const iterator = sorted.values()
    const merged = [iterator.next().value as Interval]

    for (const current of iterator) {
      const previous = merged.at(-1) as Interval

      if (previous.overlaps(current)) {
        previous.merge(current)
      } else {
        merged.push(current)
      }
    }

    return merged.map(Interval.toTuple)
  }
}
