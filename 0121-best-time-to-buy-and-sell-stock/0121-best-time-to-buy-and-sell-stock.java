class Solution {
    public int maxProfit(int[] prices) {

        int n = prices.length;

        // dp[i] = maximum profit up to day i
        int[] dp = new int[n];

        int minPrice = prices[0];

        for (int i = 1; i < n; i++) {

            minPrice = Math.min(minPrice, prices[i]);

            // Either:
            // 1. Keep previous maximum profit
            // 2. Sell today
            dp[i] = Math.max(dp[i - 1],
                             prices[i] - minPrice);
        }

        return dp[n - 1];
    }
}