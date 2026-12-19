class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && ch == s.charAt(i)) {
                    i++;
                } else {
                    return false;
                }
            }
            if (i == n) {
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna