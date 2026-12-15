class Solution {
    int []coins;
    int n;
    int [][]dp;

    public int coinChange(int[] coins, int amount) {
        n=coins.length;
        dp=new int[n+1][amount+1];
        for(int i=1;i<=amount;i++){
            dp[0][i]=(int)1e9;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                int skip=dp[i-1][j];
                int take=(int)1e9;
                if(j>=coins[i-1]){
                    take=1+dp[i][j-coins[i-1]];
                }
                dp[i][j]=Math.min(take,skip);
            }
        }
        return dp[n][amount]>=(int)1e9?-1:dp[n][amount];
    }
}