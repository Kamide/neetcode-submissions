class Solution {
    findMin(nums: number[]): number {
        return nums.reduce((a, b) => Math.min(a, b), Infinity);
    }
}
