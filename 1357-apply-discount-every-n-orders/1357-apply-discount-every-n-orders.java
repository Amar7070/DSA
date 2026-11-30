class Cashier {
    int n;
    int dis;
    int count = 0; 
    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {
        int m = products.length;
        for (int i = 0; i < m; i++) {
            map.put (products[i], prices[i]);
        }
        this.n = n;
        this.dis = discount;
    }
    
    public double getBill(int[] product, int[] amount) {
        double ans = 0;
        for (int i = 0; i < product.length; i++) {
            ans += (double)(map.get(product[i]) * amount[i]);
        }

        count++;
        if (count == n) {
            ans = (ans * 0.01 * (100 - dis));
            count = 0;
        }

        return ans;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna