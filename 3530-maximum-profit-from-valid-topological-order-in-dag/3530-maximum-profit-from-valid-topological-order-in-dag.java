
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];

        // Store prerequisites of every node.
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            pre[v] |= (1 << u);
        }

        int total = 1 << n;

        // dp[mask] = maximum profit after processing nodes in mask.
        int[] dp = new int[total];
        java.util.Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Position of the next node (1-based).
            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes.
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                // All prerequisites must be processed.
                if ((mask & pre[i]) == pre[i]) {

                    int newMask = mask | (1 << i);

                    int profit = dp[mask] + score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[total - 1];
    }
}
