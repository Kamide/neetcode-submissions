def character_replacement(string: str, max_replacements: int) -> int:
    counts: dict[str, int] = {}
    max_frequency = 0
    left = 0
    max_window_size = 0

    for right, character in enumerate(string):
        frequency = counts[character] = counts.get(character, 0) + 1
        max_frequency = max(max_frequency, frequency)

        while True:
            window_size = right - left + 1
            replacements = window_size - max_frequency

            if replacements > max_replacements:
                counts[string[left]] -= 1
                left += 1
            else:
                break

        max_window_size = max(max_window_size, window_size)

    return max_window_size


class Solution:
    def characterReplacement(self, s: str, k: int) -> int:
        return character_replacement(s, k)
