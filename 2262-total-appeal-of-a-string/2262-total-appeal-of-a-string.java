class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int last[] = new int[26];
        Arrays.fill (last, -1);

        long ans = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            int left = i - last[ch];
            int right = n - i;

            ans += 1L * left * right;

            last[ch] = i;
        } 

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna