class Solution {
  combinationSum(nums: number[], target: number): number[][] {
    let combinations: number[][] = []
    let candidate: number[] = []

    function backtrack(remaining: number, start: number): void {
      if (remaining === 0) {
        combinations.push(candidate.slice())
        return
      }

      for (let index = start; index < nums.length; index += 1) {
        let addend = nums[index]

        if (addend > remaining)
          continue

        candidate.push(addend)
        backtrack(remaining - addend, index)
        candidate.pop()
      }
    }

    backtrack(target, 0)
    return combinations
  }
}
