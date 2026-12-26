class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        int toggle[] = new int[101];

        for (int bulb : bulbs) {
            toggle[bulb]++;
        }

        for (int i = 1; i < 101; i++) {
            if (toggle[i] % 2 == 1) ans.add(i);
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna