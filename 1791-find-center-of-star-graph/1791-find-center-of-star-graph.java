class Solution {
    public int findCenter(int[][] edges) {
        int center = 0;
        int[] edg1 = edges[0];
        int[] edg2 = edges[1];

        if (edg1[0] == edg2[0] || edg1[0] == edg2[1]) {
            center = edg1[0];
        } else if (edg1[1] == edg2[0] || edg1[1] == edg2[1]) {
            center = edg1[1];
        }
        return center;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna