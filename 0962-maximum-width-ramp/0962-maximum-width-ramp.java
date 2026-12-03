class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        int ramp = 0;
        int[] max = new int[n];
        max[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            max[i] = Math.max(max[i + 1], nums[i]);
        }

        int i = 0;
        int j = 0;
        while (i < n && j < n) {
            if (nums[i] <= max[j]) {
                ramp = Math.max(ramp, j - i);
                j++;
            } else {
                i++;
            }
        }

        return ramp;
    }
}

// Time : O(n)
// Space : O(n)

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna