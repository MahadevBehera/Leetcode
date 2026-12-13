class Solution {
    public String replaceDigits(String s) {
        char[] ans = s.toCharArray();
        for (int i = 1; i < ans.length; i++) {
            if (i % 2 != 0) {
                ans[i] = (char) (ans[i - 1] + (ans[i] - '0'));
            }
        }
        return new String(ans);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna