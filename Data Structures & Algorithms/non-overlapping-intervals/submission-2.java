final class Solution {
    private static final int START = 0;
    private static final int END = 1;

    private static int byEndAscending(int[] a, int[] b) {
        return Integer.compare(a[END], b[END]);
    }

    public int eraseOverlapIntervals(final int[][] intervals) {
        if (intervals.length <= 1) {
            return 0;
        }

        Arrays.sort(intervals, Solution::byEndAscending);

        var overlaps = 0;
        var previousEnd = Integer.MIN_VALUE;

        for (final var interval : intervals) {
            if (interval[START] < previousEnd) {
                overlaps += 1;
            } else {
                previousEnd = interval[END];
            }
        }

        return overlaps;
    }
}
