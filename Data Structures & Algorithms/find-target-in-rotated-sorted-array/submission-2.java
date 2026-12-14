final class Solution {
    private static final int NOT_FOUND = -1;

    public int search(final int[] nums, final int target) {
        var leftIndex = 0;
        var rightIndex = nums.length - 1;

        while (leftIndex <= rightIndex) {
            final var midIndex = leftIndex + (rightIndex - leftIndex) / 2;
            final var midValue = nums[midIndex];

            if (midValue == target) {
                return midIndex;
            }

            final var leftHalfIsSorted = nums[leftIndex] <= midValue;

            if (leftHalfIsSorted) {
                final var targetInLeftHalf = nums[leftIndex] <= target && target < midValue;

                if (targetInLeftHalf) {
                    rightIndex = midIndex - 1;
                } else {
                    leftIndex = midIndex + 1;
                }

                continue;
            }

            // rightHalfIsSorted

            final var targetInRightHalf = midValue < target && target <= nums[rightIndex];

            if (targetInRightHalf) {
                leftIndex = midIndex + 1;
            } else {
                rightIndex = midIndex - 1;
            }
        }

        return NOT_FOUND;
    }
}
