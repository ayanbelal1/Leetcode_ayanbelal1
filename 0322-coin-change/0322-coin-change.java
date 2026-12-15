class Solution {
    int []coins;
    int n;
    int [][]dp;

    public int coinChange(int[] coins, int amount) {
        n=coins.length;
        this.coins=coins;

        dp=new int[n+1][amount+1];
        for(int []row:dp){
            Arrays.fill(row,-1);
        }
        int ans=solve(0,amount);
        return ans>=(int)1e9?-1:ans;
    }
    private int solve(int i,int amt){

        if(amt==0) return 0;
        if(i==n) return (int)1e9;
        if(dp[i][amt]!=-1) return dp[i][amt];
        int skip=solve(i+1,amt);

        int take=(int)1e9;
        if(amt>=coins[i]){
            take=1+solve(i,amt-coins[i]);
        }

        return dp[i][amt]=Math.min(take,skip);
    }
}