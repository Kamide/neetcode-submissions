class Solution:
    def combinationSum(self, nums: list[int], target: int) -> list[list[int]]:
        combinations: list[list[int]] = []
        candidate: list[int] = []

        def backtrack(remaining: int, index: int) -> None:
            if remaining == 0:
                combinations.append(candidate.copy())
                return

            if remaining < 0 or index == len(nums):
                return

            addend = nums[index]
            candidate.append(addend)
            backtrack(remaining - addend, index)
            candidate.pop()
            backtrack(remaining, index + 1)

        backtrack(target, 0)
        return combinations
