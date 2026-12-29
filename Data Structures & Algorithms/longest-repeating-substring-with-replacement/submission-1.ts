function characterReplacement(string: string, maxReplacements: number): number {
  let counts: Record<string, number> = Object.create(null)
  let maxFrequency = 0
  let left = 0
  let maxWindowSize = 0

  for (let right = 0; right < string.length; right++) {
    let character = string[right]

    let frequency = counts[character] = (counts[character] ?? 0) + 1
    maxFrequency = Math.max(maxFrequency, frequency)

    let windowSize: number
    while ((windowSize = right - left + 1) - maxFrequency > maxReplacements)
      counts[string[left++]]--

    maxWindowSize = Math.max(maxWindowSize, windowSize)
  }

  return maxWindowSize
}

class Solution {
  characterReplacement(s: string, k: number): number {
    return characterReplacement(s, k)
  }
}
