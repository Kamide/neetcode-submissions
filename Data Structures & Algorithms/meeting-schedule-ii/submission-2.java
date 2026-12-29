class Solution {
    private record Event(int time, int delta) {
    }

    private record State(int delta, int min, int max) {
        State next(Event event) {
            var delta = this.delta + event.delta();
            return new State(
                delta,
                Math.min(min, delta),
                Math.max(max, delta)
            );
        }

        State combine(State other) {
            return new State(
                delta + other.delta,
                Math.min(min, delta + other.min),
                Math.max(max, delta + other.max)
            );
        }
    }

    public int minMeetingRooms(List<Interval> intervals) {
        return intervals
            .parallelStream()
            .flatMap(interval ->
                Stream.of(
                    new Event(interval.start, 1),
                    new Event(interval.end, -1)
                )
            )
            .sorted(
                Comparator
                    .comparingInt(Event::time)
                    .thenComparingInt(Event::delta)
            )
            .reduce(
                new State(0, 0, 0),
                State::next,
                State::combine
            )
            .max();
    }
}
