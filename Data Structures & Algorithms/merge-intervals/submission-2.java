final class Solution {
    private static final int START = 0;
    private static final int END = 1;

    private static int byStartAscending(final int[] left, final int[] right) {
        return Integer.compare(left[START], right[START]);
    }

    private static boolean overlaps(final int[] left, final int[] right) {
        return right[START] <= left[END];
    }

    private static void mergeLeft(final int[] left, final int[] right) {
        left[END] = Math.max(left[END], right[END]);
    }

    public int[][] merge(final int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }

        Arrays.sort(intervals, Solution::byStartAscending);

        var write = 0;

        for (var read = 1; read < intervals.length; read += 1) {
            final var current = intervals[write];
            final var next = intervals[read];

            if (overlaps(current, next)) {
                mergeLeft(current, next);
            } else {
                write += 1;
                intervals[write] = next;
            }
        }

        return Arrays.copyOf(intervals, write + 1);
    }
}
