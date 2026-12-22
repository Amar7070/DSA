class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);
        
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) count++;
        }

        int ans = 0;

        if (count <= k) return ans;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count--;
                ans += freq[i];
            }

            if (count <= k) return ans;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna