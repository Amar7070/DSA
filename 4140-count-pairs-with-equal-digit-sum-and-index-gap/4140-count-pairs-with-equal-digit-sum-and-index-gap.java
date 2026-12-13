class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        
        long ans = 0;

        for (int i = 0; i < n; i++) {
            int num = nums[i];
            int sum = 0;

            while (num > 0) {
                int l = num % 10;
                sum += l;
                num /= 10;
            }

            nums[i] = sum;

            if (i - d >= 0) map.put(nums[i - d], map.getOrDefault(nums[i - d], 0) + 1);
            ans += map.getOrDefault(sum, 0);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna