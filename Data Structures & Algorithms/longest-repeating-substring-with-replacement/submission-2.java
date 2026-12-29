class Solution {
    public int characterReplacement(String string, int maxReplacements) {
        var counts = new int[26];
        var maxFrequency = 0;
        var left = 0;
        var maxWindowSize = 0;

        for (var right = 0; right < string.length(); right++) {
            var character = string.charAt(right);

            var frequency = ++counts[character - 'A'];
            maxFrequency = Math.max(maxFrequency, frequency);

            int windowSize;
            while ((windowSize = right - left + 1) - maxFrequency > maxReplacements)
                counts[string.charAt(left++) - 'A']--;

            maxWindowSize = Math.max(maxWindowSize, windowSize);
        }

        return maxWindowSize;
    }
}
