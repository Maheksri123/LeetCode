class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int size = 1 << n;
        int[] dp = new int[size];
        java.util.Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Integer.MIN_VALUE) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & prereqMask[v]) == prereqMask[v]) {
                    int nextMask = mask | (1 << v);
                    int candidate = dp[mask] + score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return dp[size - 1];
    }
}