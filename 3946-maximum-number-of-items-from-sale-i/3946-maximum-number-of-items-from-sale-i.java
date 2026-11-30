class Solution {
    public int[][] mem = new int[1001][1501];

    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] copies = new int[n]; // copies[i] = count of copies if I buy ith item.
        int cheapestItemPrice = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            cheapestItemPrice = Math.min(cheapestItemPrice, items[i][1]);
            int copy = 0;
            for (int j = 0; j < n; j++) {
                if (i == j)
                    continue;

                if (items[j][0] % items[i][0] == 0) {
                    copy++;
                }
            }
            copies[i] = copy;
        }
        return solve(n, items, budget, copies, cheapestItemPrice);
    }

    private int solve(int n, int[][] items, int budget, int[] copies, int cheapestItemPrice) {
        if (n == 0) {
            return budget / cheapestItemPrice;
        }

        if (mem[n][budget] > 0) {
            return mem[n][budget];
        }

        int take = 0;
        int price = items[n - 1][1];
        if (price <= budget) {
            take = 1 + copies[n - 1] + solve(n - 1, items, budget - price, copies, cheapestItemPrice);
        }
        int skip = solve(n - 1, items, budget, copies, cheapestItemPrice);

        mem[n][budget] = Math.max(take, skip);
        return mem[n][budget];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna