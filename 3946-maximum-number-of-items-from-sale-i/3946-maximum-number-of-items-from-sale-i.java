class Solution {
    int n;
    int [][]items;
    int []free;
    int [][][]dp;

    public int maximumSaleItems(int[][] items, int budget) {
        n=items.length;
        this.items=items;
        free=new int[n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j){
                    if(items[j][0]%items[i][0]==0){
                        free[i]++;
                    }
                }
            }
        }

        dp=new int[n+1][budget+1][2];
        for(int [][]rows:dp){
            for(int []row:rows){
                Arrays.fill(row,-1);
            }
        }

        return solve(0,budget,0);
    }
    private int solve(int i,int budget,int bought){


        if(i>=n || budget<=0) return 0;

        if(dp[i][budget][bought]!=-1) return dp[i][budget][bought];
        int skip=solve(i+1,budget,0);

        int take=0;
        if(bought==0){
            if(budget-items[i][1]>=0){
                take=1+free[i]+solve(i,budget-items[i][1],1);
            }
        }
        else{
            if(budget-items[i][1]>=0){
                take=1+solve(i,budget-items[i][1],1);
            }
        }

        return dp[i][budget][bought]=Math.max(take,skip);
    }
}