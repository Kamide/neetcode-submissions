from functools import cache


class Solution:
    def rob(self, nums: list[int]) -> int:
        if len(nums) == 1:
            return nums[0]

        @cache
        def dfs(index: int, limit: int) -> int:
            if index >= limit:
                return 0

            return max(
                nums[index] + dfs(index + 2, limit),
                dfs(index + 1, limit),
            )

        return max(
            dfs(0, len(nums) - 1),
            dfs(1, len(nums)),
        )
