class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int leader = arr[n - 1];
        arr[n - 1] = -1;

        for (int i = n - 2; i >= 0; i--) {
            int element = arr[i];
            arr[i] = leader;
            if (element > leader) {
                leader = element;
            }
        }
        return arr;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna