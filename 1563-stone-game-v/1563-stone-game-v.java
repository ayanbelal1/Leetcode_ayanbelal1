class Solution {
    int n;
    int []stoneValue,prefix;
    int [][]dp;
    public int stoneGameV(int[] stoneValue) {
        n=stoneValue.length;
        this.stoneValue=stoneValue;
        prefix=new int[n];
        prefix[0]=stoneValue[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+stoneValue[i];
        }
        dp=new int[n+1][n+1];
        for(int []row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,n-1);
    }
    
    private int solve(int i,int j){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int max=(int)-1e9;
        for(int k=i+1;k<=j;k++){
            int sum1=prefix[k-1]-(i>0?prefix[i-1]:0);
            int sum2=prefix[j]-prefix[k-1];
            int score=sum1==sum2?Math.max(sum1+solve(i,k-1),sum2+solve(k,j)):sum1>sum2?sum2+solve(k,j):sum1+solve(i,k-1);
            max=Math.max(max,score);
        }
        return dp[i][j]=max;
    }
}