class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] sufCost = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            sufCost[i] = sufCost[i + 1] + cost[i];
        }

        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            for (int r = i; r < n; r++) {
                int next = r + 1;
                long firstSubarrayCost = (prefNum[next] + k) * (prefCost[next] - prefCost[i]);
                long shiftPenalty = k * sufCost[next];
                long total = firstSubarrayCost + shiftPenalty + dp[next];
                if (total < best) {
                    best = total;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}