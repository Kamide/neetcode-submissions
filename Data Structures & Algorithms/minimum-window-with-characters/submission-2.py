from collections import Counter


def min_window_of(source: str, target: str) -> str:
    min_window = ""

    if not source or not target:
        return min_window

    target_counter = Counter[str](target)
    window_counter = Counter[str]()
    required = len(target_counter)
    matched = 0
    left = 0

    for right, char in enumerate(source):
        window_counter[char] += 1

        if (
            char in target_counter
            and window_counter[char] == target_counter[char]
        ):
            matched += 1

        while matched == required:
            window = source[left:right + 1]

            if not min_window or len(window) < len(min_window):
                min_window = window

            removed_char = source[left]
            window_counter[removed_char] -= 1

            if (
                removed_char in target_counter
                and window_counter[removed_char] < target_counter[removed_char]
            ):
                matched -= 1

            left += 1

    return min_window


class Solution:
    def minWindow(self, s: str, t: str) -> str:
        return min_window_of(s, t)
