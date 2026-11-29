class Solution {
    dailyTemperatures(temperatures: number[]): number[] {
        const numberOfDays = temperatures.length;
        const daysUntilWarmer = new Array<number>(numberOfDays).fill(0);
        const stack = new Array<number>();

        for (let currentDay = 0; currentDay < numberOfDays; currentDay += 1) {
            const currentTemperature = temperatures[currentDay];

            resolvingPreviousDays: while (stack.length > 0) {
                const previousTemperature = temperatures[stack.at(-1)!];
                const isNotWarmer = currentTemperature <= previousTemperature;

                if (isNotWarmer) {
                    break resolvingPreviousDays;
                }

                const previousDay = stack.pop()!;
                daysUntilWarmer[previousDay] = currentDay - previousDay;
            }

            stack.push(currentDay);
        }

        return daysUntilWarmer;
    }
}
