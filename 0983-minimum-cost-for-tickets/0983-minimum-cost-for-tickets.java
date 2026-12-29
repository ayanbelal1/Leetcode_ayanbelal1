class Solution {
    int n;
    int []days,costs;
    int [][]dp;

    public int mincostTickets(int[] days, int[] costs) {
        n=days.length;
        this.days=days;
        this.costs=costs;
        dp=new int[n+1][400];
        for(int []row:dp){
            Arrays.fill(row,-1);
        }

        return solve(0,0);
    }
    private int solve(int i,int elapsed){
        if(i>=n) return 0;
        if(dp[i][elapsed]!=-1) return dp[i][elapsed];

        int min=(int)1e9;
        int day=days[i];

        if(day<=elapsed) return dp[i][elapsed]=solve(i+1,elapsed);

        for(int x=0;x<3;x++){
            elapsed=(x==0)?day:(x==1)?day+6:day+29;
            int cost=costs[x]+solve(i+1,elapsed);
            min=Math.min(min,cost);
        }
        return dp[i][elapsed]=min;
    }
}