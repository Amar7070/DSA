class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int dp0[] = new int[n];
        int dp1[] = new int[n];
        dp0[0] = 1; dp1[0] = 1;

        int ans = 1;
        for (int i = 1; i < n; i++) {
            dp0[i] = 1;
            dp1[i] = 2;
            if (nums[i] >= nums[i - 1]) {
                dp0[i] = dp0[i - 1] + 1;
                dp1[i] = dp1[i - 1] + 1;
            }
            
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                dp1[i] = Math.max(dp1[i], dp0[i - 2] + 2);
            }

            ans = Math.max(ans, Math.max(dp1[i], dp0[i - 1] + 1));
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna