class Solution {
    public int maxWidthRamp(int[] nums) {
        int n = nums.length;
        Stack<Integer> monotonicStack = new Stack<>(); // decreasing order stack 
        monotonicStack.push(0); // storing only index of elements
        for (int i = 1; i < n; i++) {
            Integer top = monotonicStack.peek();
            if (nums[top] > nums[i]) {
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
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna