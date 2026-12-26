class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> ans = new ArrayList<>();

        int count = 1;
        int prev = bulbs.get(0);
        for (int i = 1; i < bulbs.size(); i++) {
            prev = bulbs.get(i - 1);
            int curr = bulbs.get(i);

            if (prev == curr) {
                count++;
            }
            else {
                if (count % 2 == 1) {
                    ans.add(prev);
                }
                count = 1;
                prev = curr;
            }
        }

        if (count % 2 == 1) {
            ans.add(prev);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna