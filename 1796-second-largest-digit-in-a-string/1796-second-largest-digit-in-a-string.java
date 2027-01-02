class Solution {
    public int secondHighest(String s) {
        int largest = -1;
        int secondLargest = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int num = c - '0';
                if (num > largest) {
                    secondLargest = largest;
                    largest = num;
                } else if (num < largest && num > secondLargest) {
                    secondLargest = num;
                }
            }
        }
        return secondLargest;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna