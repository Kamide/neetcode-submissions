class Solution {
    public int rob(int[] nums) {
        var previousPrevious = 0;
        var previous = 0;

        for (var num : nums) {
            var current = Math.max(
                num + previousPrevious,
                previous
            );

            previousPrevious = previous;
            previous = current;
        }

        return previous;
    }
}
