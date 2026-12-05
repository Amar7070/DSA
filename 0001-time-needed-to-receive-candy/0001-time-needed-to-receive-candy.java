class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int ans = 0;
        while (numChildren + numAdults >= 12) {
            if (numChildren < 8) return ans;
            int a = 4, b = 8;
            ans += 5;
            if (numAdults < a) {
                a = a - numAdults;
                numAdults = 0;
            }
            else {
                numAdults -= a;
                a = 0;
            }

            numChildren -= (a + b);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna