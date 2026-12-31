from functools import cache


class Solution:
    def rob(self, nums: list[int]) -> int:
        @cache
        def dfs(index: int) -> int:
            if index >= len(nums):
                return 0

            # (A)->(B)->(C)
            return max(
                nums[index] + dfs(index + 2),  # (A)->(C)
                dfs(index + 1),  # (B)
            )

        return dfs(0)
