class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new LinkedHashMap<>();
        for (String str : arr) {
            if (!map.containsKey(str)) {
                map.put(str, 0);
            }
            map.put(str, (map.get(str)) + 1);
        }

        int unique = 0;
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue() == 1) {
                unique++;
            }
            if (unique == k)
                return e.getKey();
        }

        return "";
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna