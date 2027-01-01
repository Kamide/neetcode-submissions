class Solution {
    public int rob(int[] nums) {
        var houses = nums.length;

        return switch (houses) {
            case 0 -> 0;
            case 1 -> nums[0];

            default -> Math.max(
                robBetween(nums, 0, houses - 1),
                robBetween(nums, 1, houses)
            );
        };
    }

    private int robBetween(int[] nums, int start, int end) {
        var previousPrevious = 0;
        var previous = 0;

        for (var house = start; house < end; house++) {
            var current = Math.max(
                nums[house] + previousPrevious,
                previous
            );

            previousPrevious = previous;
            previous = current;
        }

        return previous;
    }
}
