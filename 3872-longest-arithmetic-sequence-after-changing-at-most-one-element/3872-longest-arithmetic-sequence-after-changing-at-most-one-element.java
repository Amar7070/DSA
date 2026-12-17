class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int pre[] = new int[n];
        int suff[] = new int[n];

        Arrays.fill (pre, 2);
        Arrays.fill (suff, 2);
        pre[0] = 1;

        int diff = nums[1] - nums[0];

        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] == diff) pre[i] = pre[i - 1] + 1;
            else diff = nums[i] - nums[i - 1];
        }

        suff[n - 1] = 1;
        diff = nums[n - 1] - nums[n - 2];

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == diff) suff[i] = suff[i + 1] + 1;
            else diff = nums[i + 1] - nums[i];
        }

        int ans = Math.max(3, Math.max(suff[1] + 1, pre[n - 2] + 1));

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max (ans, pre[i - 1] + 1);
            ans = Math.max (ans, suff[i + 1] + 1);

            int dif = nums[i + 1] - nums[i - 1];

            if (dif % 2 != 0) continue;

            int d = dif / 2;

            int left = 1;
            int right = 1;

            if (i - 2 >= 0 && nums[i - 1] - nums[i - 2] == d) {
                left = pre[i - 1];
            }

            if (i + 2 < n && nums[i + 2] - nums[i + 1] == d) {
                right = suff[i + 1];
            }

            ans = Math.max (ans, left + right + 1);
        }

        return Math.min(ans, n);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna