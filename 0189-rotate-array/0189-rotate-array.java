class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        if (k != 0) {
            int[] result = new int[n];
            int idx = 0;

            for (int i = (n - k); i < n; i++) {
                result[idx] = nums[i];
                idx++;
            }

            for (int i = 0; i < (n - k); i++) {
                result[idx] = nums[i];
                idx++;
            }

            for (int i = 0; i < n; i++) {
                nums[i] = result[i];
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna