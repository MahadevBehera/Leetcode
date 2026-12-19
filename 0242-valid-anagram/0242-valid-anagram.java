class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        char[] arr = new char[26];
        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        char[] arr1 = new char[26];
        for (char c : t.toCharArray()) {
            arr1[c - 'a']++;
        }

        return new String(arr).equals(new String(arr1));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna