class Solution:
    def dailyTemperatures(self, temperatures: list[int]) -> list[int]:
        days_until_warmer = [0] * len(temperatures)
        stack: list[int] = []

        for current_day, current_temperature in enumerate(temperatures):
            while stack:
                previous_temperature = temperatures[stack[-1]]
                is_not_warmer = current_temperature <= previous_temperature

                if is_not_warmer:
                    break

                previous_day = stack.pop()
                days_until_warmer[previous_day] = current_day - previous_day

            stack.append(current_day)

        return days_until_warmer
