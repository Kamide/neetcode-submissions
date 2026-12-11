final class Solution {
    public int findMin(final int[] nums) {
        var left = 0;
        var right = nums.length - 1;

        while (left < right) {
            final var mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }
}
