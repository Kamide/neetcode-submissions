class Solution {
    public String minWindow(String source, String target) {
        if (source.isEmpty() || target.isEmpty() || source.length() < target.length())
            return "";

        var count = new int[128];

        for (var index = 0; index < target.length(); index++)
            count[target.charAt(index)]++;

        int minLeft = 0,
            minRight = -1;

        for (int left = 0, right = 0, remaining = target.length(); right < source.length(); right++) {
            var candidate = source.charAt(right);

            if (count[candidate] > 0)
                remaining--;

            count[candidate]--;

            while (remaining == 0) {
                if (minRight == -1 || right - left < minRight - minLeft) {
                    minRight = right;
                    minLeft = left;
                }

                var rejected = source.charAt(left);

                count[rejected]++;

                if (count[rejected] > 0)
                    remaining++;

                left++;
            }
        }

        if (minRight == -1)
            return "";

        return source.substring(minLeft, minRight + 1);
    }
}
