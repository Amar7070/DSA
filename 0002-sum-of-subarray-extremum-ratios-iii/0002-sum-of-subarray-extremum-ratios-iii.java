class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        int count = 1;
        long ans = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] == nums[i - 1]) {
                count++;
            }
            else {
                ans += (1L * count * (count + 1)) / 2;
                count = 1;
            }
        }

        ans += (1L * count * (count + 1)) / 2;
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna