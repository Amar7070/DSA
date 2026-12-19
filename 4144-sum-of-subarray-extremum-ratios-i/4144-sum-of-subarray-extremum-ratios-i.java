class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;

        double ans = 0;

        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int j = i; j < n; j++) {
                max = Math.max (max, nums[j]);
                min = Math.min (min, nums[j]);
                
                ans += (double)max / min;
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna