class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(a, bc);

        long l = 1;
        long r = 2000000000;
        
        long ans = 0;
        while (l <= r) {
            long mid = l + (r - l) / 2;

            long count = mid / a + mid / b + mid / c;
            count -= mid / ab;
            count -= mid / bc;
            count -= mid / ac;
            count += mid / abc;

            if (count >= n) {
                ans = mid;
                r = mid - 1;
            }
            else l = mid + 1;
        }

        return (int)ans;
    }

    long gcd (long a, long b) {
        if (b == 0) return a;
        return gcd (b, a % b);
    }

    long lcm (long a, long b) {
        return (a / gcd (a, b)) * b;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna