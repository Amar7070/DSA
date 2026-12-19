class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (n < sb.length()) return false;
            if (n == sb.length()) return sb.toString().indexOf(s) == 0;
            // System.out.println(sb.toString());
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna