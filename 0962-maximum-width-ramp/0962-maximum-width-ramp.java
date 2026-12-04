class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        // storing only index of elements
        Stack<Integer> monotonicStack = new Stack<>(); // decreasing order stack 
        for (int i = 0; i < n; i++) {
            if (monotonicStack.isEmpty() || nums[monotonicStack.peek()] > nums[i]) {
                monotonicStack.push(i);
            }
        }

        int j = n - 1;
        int ramp = 0;
        while (!monotonicStack.isEmpty() && j >= 0) {
            Integer top = monotonicStack.peek();
            if (nums[top] <= nums[j]) {
                ramp = Math.max(ramp, j - top);
                monotonicStack.pop();
            } else {
                j--;
            }
        }
        return ramp;
    }

    // Time : O(n)
    // Space : O(n)
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna