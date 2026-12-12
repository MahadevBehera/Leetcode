class Solution {
    public boolean check(int[] nums) {
        int n = nums.length;
        int[] sorted = new int[n];

        for (int rotate = 0; rotate < n; rotate++) {
            int idx = 0;
            for (int i = rotate; i < n; i++) {
                sorted[idx] = nums[i];
                idx++;
            }

            for (int i = 0; i < rotate; i++) {
                sorted[idx] = nums[i];
                idx++;
            }

            // check the array is sorted or not
            boolean isSorted = true;
            for (int i = 1; i < n; i++) {
                if (sorted[i] < sorted[i - 1]) {
                    isSorted = false;
                    break;
                }
            }

            if (isSorted) {
                return true;
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna