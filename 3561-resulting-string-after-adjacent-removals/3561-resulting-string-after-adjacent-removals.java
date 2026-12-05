class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (!sb.isEmpty()) {
                char prev = sb.charAt(sb.length() - 1);
                if (Math.abs(prev - ch) == 1 || Math.abs(prev - ch) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                else {
                    sb.append(ch);
                }
            }
            else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna