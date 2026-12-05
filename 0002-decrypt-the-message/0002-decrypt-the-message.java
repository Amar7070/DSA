class Solution {
    public String decryptMessage(String s) {
        String[] str = s.split(" ");

        for (int i = 0; i < str.length; i++) {
            str[i] = solve (str[i]);
        }

        return String.join(" ", str);
    }

    private String solve (String s) {
        StringBuilder sb = new StringBuilder();
        int idx = s.indexOf("#");
        String num = s.substring(idx + 1);
        int k = Integer.parseInt(num) % 26;
        s = s.substring(0, idx);
        for (char ch : s.toCharArray()) {
            int curr = ch - 'a';
            if (curr < k) {
                int next = k;
                next -= curr;
                curr = 26 - next;
            }
            else curr -= k;
            sb.append((char)(curr + 'a'));
        }
        
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna