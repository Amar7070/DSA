class Solution {
    int mod = 1000000007;
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        int m = Integer.MIN_VALUE;
        
        for (int num : nums) {
            m = Math.max (m, num);
        }

        int dp[][] = new int[n][m + 2];

        for (int d[] : dp) Arrays.fill(d, -1);
        
        long ans = 0;
        for (int i = 1; i <= nums[0]; i++) {
            ans = (ans + solve (0, i, nums, dp)) % mod;
        }

        return (int)ans;
    }

    private long solve (int idx, int val, int nums[], int dp[][]) {
        if (val < 1 || val > nums[idx]) return 0;

        if (idx == nums.length - 1) return 1;

        if (dp[idx][val] != -1) return dp[idx][val];

        long ans = 0;
        ans = (ans + solve (idx + 1, val - 1, nums, dp)) % mod;
        ans = (ans + solve (idx + 1, val, nums, dp)) % mod;
        ans = (ans + solve (idx + 1, val + 1, nums, dp)) % mod;

        return dp[idx][val] = (int)ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna