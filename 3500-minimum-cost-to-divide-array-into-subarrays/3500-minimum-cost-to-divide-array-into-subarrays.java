class Solution {
    int n;
    public long minimumCost(int[] nums, int[] cost, int k) {
        n = nums.length;

        long[] dp = new long[1001];
        Arrays.fill(dp, -1);

        long[] prefix_sum = new long[n];
        long[] cost_prefix_sum = new long[n];

        prefix_sum[0] = nums[0];
        cost_prefix_sum[0] = cost[0];

        for(int i = 1; i < n; i++){
            prefix_sum[i] = prefix_sum[i-1] + nums[i];
            cost_prefix_sum[i] = cost_prefix_sum[i-1] + cost[i];
        }

        return solve(0, k, prefix_sum, cost_prefix_sum, dp);
    }

    private long solve(int l, int k, long[] prefixNums, long[] prefixCost, long[] memo) {

        if (l == n) {
            return 0;
        }

        if (memo[l] != -1) {
            return memo[l];
        }

        long best = Long.MAX_VALUE;

        long costBeforeStart  = (l > 0) ? prefixCost[l - 1] : 0;
        long remainingCostSum = prefixCost[n - 1] - costBeforeStart; //[l...n-1] ka cost sum milgaya

        for (int r = l; r < n; r++) {
            long subarrayCostSum = prefixCost[r] - costBeforeStart; //l...r ka cost sum

            //current subarray l...r = X+Y
            long currSubArrayCost = (prefixNums[r] * subarrayCostSum) + (k * remainingCostSum);

            best = Math.min(best, currSubArrayCost + solve(r + 1, k, prefixNums, prefixCost, memo));
        }

        return memo[l] = best;
    }
}