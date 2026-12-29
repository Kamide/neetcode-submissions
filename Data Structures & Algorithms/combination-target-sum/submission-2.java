class Solution {
    private record Frame(int pathLength, int remaining, int index) {}

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        var combinations = new ArrayList<List<Integer>>();
        var candidate = new ArrayDeque<Integer>();

        var stack = new ArrayDeque<Frame>();
        stack.push(new Frame(0, target, 0));

        while (!stack.isEmpty()) {
            var frame = stack.pop();

            var pathLength = frame.pathLength();
            while (candidate.size() > pathLength)
                candidate.removeLast();

            var remaining = frame.remaining();
            if (remaining == 0) {
                combinations.add(List.copyOf(candidate));
                continue;
            }

            var index = frame.index();
            if (remaining < 0 || index == nums.length)
                continue;

            stack.push(new Frame(pathLength, remaining, index + 1));

            var addend = nums[index];
            if (addend <= remaining) {
                candidate.add(addend);

                stack.push(new Frame(pathLength + 1, remaining - addend, index));
            }
        }

        return combinations;
    }
}
