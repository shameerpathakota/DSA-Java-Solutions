class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int INF = (int)1e9;

        int[][] dp = new int[n+1][amount+1];
        for(int i = 0; i <= n; i++){
            dp[i][0] = 0;
        }

        for(int i = 1; i <= amount; i++){
            dp[0][i] = INF;
        }

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= amount; j++){
                if(coins[i-1] <= j){
                    dp[i][j] = Math.min(1 + dp[i][j-coins[i-1]], dp[i-1][j]);
                }
                else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        return dp[n][amount] == INF ? -1 : dp[n][amount];
    }

    /*
    1. Initializing the First Column (amount = 0, dp[i][0])
We fill the entire zeroth column (i = 0 to n) with 0 for Minimum Coins or 1 for Total Ways because a target amount of 0 requires 0 coins—which simultaneously represents the single valid empty choice {}—and serves as the base anchor that every later subproblem builds upon. We do this with a single loop (for (int i = 0; i <= n; i++) dp[i][0] = base;), so for coins = [2, 5], every row starts at j = 0 with 0 coins (or 1 way) before evaluating any coin values.

2. Initializing the First Row (0 coins available, dp[0][j])
We fill the zeroth row from j = 1 to amount with INF ((int) 1e9) for Minimum Coins or 0 for Total Ways—deliberately skipping j = 0 so dp[0][0] isn't overwritten—because forming any positive amount with zero available coins is impossible, and INF acts as a safe ceiling that Math.min discards once a real coin path exists. We do this using a loop starting at 1 (for (int j = 1; j <= amount; j++) dp[0][j] = invalid;), turning row 0 into [0, INF, INF, INF, INF] (or [1, 0, 0, 0, 0]) for amount = 4.

3. Filling the DP Table (dp[i][j] Transitions)
We sweep through nested loops (i = 1 to n, j = 1 to amount), comparing the exclude state directly above (dp[i - 1][j]) against the include state on the same row (dp[i][j - coins[i - 1]], staying on row i because coin supply is infinite) whenever coins[i - 1] <= j, taking Math.min(1 + include, exclude) for Minimum Coins or (include + exclude) % MOD for Total Ways. For coins = [2, 5] and amount = 4, row 1 (coin = 2) reuses itself at j = 4 by looking back at dp[1][2], producing 1 + 1 = 2 minimum coins (or 1 way: {2, 2}), while row 2 (coin = 5) simply copies row 1 down since 5 > 4.
    */
}