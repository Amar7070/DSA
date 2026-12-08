class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        long sum = 0;
        for (int num : nums) sum += num;

        long currSum = 0;
        int ans = 0;
        long avgDiff = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            currSum += nums[i];
            long currAvgDiff = Math.abs (currSum / (i + 1) - ((i == n - 1) ? 0 : (sum - currSum) / (n - i - 1)));
            if (currAvgDiff < avgDiff) {
                avgDiff = currAvgDiff;
                ans = i;
            }
        }

        return ans;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna