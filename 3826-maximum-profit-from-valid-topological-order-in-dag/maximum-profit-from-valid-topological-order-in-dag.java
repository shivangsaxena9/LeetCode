class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int full = (1 << n) - 1;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            int cur = dp[mask];
            if (cur < 0) continue;

            int pos = Integer.bitCount(mask) + 1;
            for (int rem = full ^ mask; rem != 0; rem &= rem - 1) {
                int v = Integer.numberOfTrailingZeros(rem);
                if ((pre[v] & mask) == pre[v]) {
                    int next = mask | (1 << v);
                    dp[next] = Math.max(dp[next], cur + score[v] * pos);
                }
            }
        }
        return dp[full];
    }
}