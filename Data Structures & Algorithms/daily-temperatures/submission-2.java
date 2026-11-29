final class Solution {
    public int[] dailyTemperatures(final int[] temperatures) {
        final var numberOfDays = temperatures.length;
        final var daysUntilWarmer = new int[numberOfDays];
        final var stack = new ArrayDeque<Integer>();

        for (var currentDay = 0; currentDay < numberOfDays; currentDay += 1) {
            final var currentTemperature = temperatures[currentDay];

            resolvingPreviousDays:
            while (!stack.isEmpty()) {
                final var previousTemperature = temperatures[stack.peek()];
                final var isNotWarmer = currentTemperature <= previousTemperature;

                if (isNotWarmer) {
                    break resolvingPreviousDays;
                }

                final var previousDay = stack.pop();
                daysUntilWarmer[previousDay] = currentDay - previousDay;
            }

            stack.push(currentDay);
        }

        return daysUntilWarmer;
    }
}
