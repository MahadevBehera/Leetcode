class Solution {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];

        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }

        List<Integer> list = new ArrayList<>();
        for (int freq : arr) {
            if (freq > 0) {
                list.add(freq);
            }
        }
        Collections.sort(list);
        int d = list.size() - k;
        if (d <= 0)
            return 0;
        else {
            int result = 0;
            for (int i = 0; i < d; i++) {
                result = result + list.get(i);
            }
            return result;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna