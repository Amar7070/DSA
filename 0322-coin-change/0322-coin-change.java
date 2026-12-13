class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;

        int dp[][] = new int[n][amount + 1];

        for (int row[] : dp) Arrays.fill (row, -1);

        int ans = solve (0, coins, amount, dp);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    private int solve (int i, int coins[], int amount, int dp[][]) {
        if (amount == 0) return 0;
        if (i == coins.length) return Integer.MAX_VALUE;

        if (dp[i][amount] != -1) return dp[i][amount];

        int notTake = solve (i + 1, coins, amount, dp);
        int take = Integer.MAX_VALUE;
        if (coins[i] <= amount) {
            int curr = solve(i, coins, amount - coins[i], dp);
            if (curr != Integer.MAX_VALUE) {
                take = 1 + curr;
            }
        }

        return dp[i][amount] = Math.min (take, notTake);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna