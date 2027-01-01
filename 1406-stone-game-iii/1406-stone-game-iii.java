class Solution {
    int n;
    int []prefix,dp;
    public String stoneGameIII(int[] stoneValue) {
        n=stoneValue.length;
        prefix=new int[n];
        dp=new int[n+1];
        Arrays.fill(dp,(int)-1e9);
        prefix[0]=stoneValue[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+stoneValue[i];
        }

        int ans=solve(0);
        return ans==0?"Tie":ans>0?"Alice":"Bob";
    }
    private int solve(int i){
        if(i>=n) return 0;
        if(dp[i]!=(int)-1e9) return dp[i];

        int max=(int)-1e9;
        for(int x=1;x<=3;x++){
            max=Math.max(max,(prefix[Math.min(i+x-1,n-1)]-(i==0?0:prefix[i-1]))-solve(i+x));
        }
        return dp[i]=max;
    }
}