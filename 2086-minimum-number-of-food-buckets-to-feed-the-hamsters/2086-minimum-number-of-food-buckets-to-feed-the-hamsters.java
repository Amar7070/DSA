class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();

        StringBuilder sb = new StringBuilder(hamsters);
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (sb.charAt(i) == '.' || sb.charAt(i) == 'F') continue;
            
            if (i > 0 && sb.charAt(i - 1) == 'F') continue;

            if (i + 1 < n && sb.charAt(i + 1) == '.') {
                sb.setCharAt(i + 1,'F');
                ans++;
            }
            else if (i > 0 && sb.charAt(i - 1) == '.') {
                sb.setCharAt(i - 1,'F');
                ans++;
            }
            else return -1;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna