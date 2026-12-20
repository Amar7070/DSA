class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = limits.length;

        int ans = 0;

        int freq[] = new int[26];

        for (char ch : word.toCharArray()) {
            freq[ch - 'a']++;
        }

        for (int i = 0; i < n; i++) {
            char ch = chars.charAt(i);
            if (freq[ch - 'a'] > 0) {
                ans += Math.min(limits[i], freq[ch - 'a']);
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna