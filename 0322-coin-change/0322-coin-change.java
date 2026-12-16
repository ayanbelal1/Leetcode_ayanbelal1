class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;

        int []dp=new int[amount+1];
        for (int i=1;i<=amount;i++) {
            dp[i]=(int)1e9;
        }

        for (int i=0;i<n;i++) {
            for (int a=1;a<=amount;a++) {
                if (a>=coins[i]) {
                    dp[a]=Math.min(dp[a],1+dp[a-coins[i]]);
                }
            }
        }
        return dp[amount]>=(int)1e9?-1:dp[amount];
    }
}