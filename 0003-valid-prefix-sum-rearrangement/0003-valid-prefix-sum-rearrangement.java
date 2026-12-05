class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);

        for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

        boolean flag = false;
        
        int ans[] = new int[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (sum == k) {
                if (nums[i] == nums[n - 1]) flag = true;
                ans[i] = nums[n - 1];
                ans[n - 1] = nums[i];
                sum -= nums[i];
                sum += nums[n - 1];
                nums[n - 1] = nums[i];
            }
            else ans[i] = nums[i];
        }

        if (!flag) return ans;

        Arrays.sort(nums);
        flag = false;
        sum = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            if (sum == k) {
                if (nums[i] == nums[n - 1]) return new int[]{};
                ans[i] = nums[n - 1];
                ans[n - 1] = nums[i];
                sum -= nums[i];
                sum += nums[n - 1];
                nums[n - 1] = nums[i];
            }
            else ans[i] = nums[i];
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna