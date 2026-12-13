class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        int dp[][] = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                }
                else {
                    dp[i][j] = Math.max (dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][m];
        // return solve (n, m, text1, text2, dp);
    }

    // private int solve (int n, int m, String text1, String text2, int dp[][]) {
    //     if (m == 0 || n == 0) return 0;

    //     if (dp[n][m] != -1) return dp[n][m];

    //     if (text1.charAt(n - 1) == text2.charAt(m - 1)) {
    //         return dp[n][m] = 1 + solve (n - 1, m - 1, text1, text2, dp);
    //     }

    //     return dp[n][m] = Math.max(solve (n, m - 1, text1, text2, dp), solve (n - 1, m, text1, text2, dp));
    // }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna