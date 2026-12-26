class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] bulbArr = new boolean[101];
        for (int bulb : bulbs) {
            bulbArr[bulb] = !bulbArr[bulb];
        }
        List<Integer> result = new ArrayList<>();
        for (int i = 1; i < 101; i++) {
            if (bulbArr[i]) {
                result.add(i);
            }
        }
        return result;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna