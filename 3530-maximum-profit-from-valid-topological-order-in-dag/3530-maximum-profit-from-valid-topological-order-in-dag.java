class Solution {
    int n;
    ArrayList<ArrayList<Integer>>adj;
    int []inDegree,score;
    int []dp;
    public int maxProfit(int n, int[][] edges, int[] score) {
        adj=new ArrayList<>();
        this.n=n;
        this.score=score;
        dp=new int[(1<<n)];
        for(int i=0;i<(1<<n);i++){
            dp[i]=-1;
        }
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int []all:edges){
            adj.get(all[0]).add(all[1]);
        }
        inDegree=new int[n];
        for(int i=0;i<n;i++){
            calcInDegree(i);
        }
        return solve(0);
    }
    private int solve(int mask){
        if(mask==(1<<n)-1) return 0;
        if(dp[mask]!=-1) return dp[mask];

        int count=Integer.bitCount(mask);
        int pos=count+1;
        int max=(int)-1e9;
        for(int i=0;i<n;i++){
            if(inDegree[i]!=0){
                continue;
            }
            if((mask&(1<<i))!=0){
                continue;
            }
            for(int all:adj.get(i)){
                inDegree[all]--;
            }
            max=Math.max(max,(pos*score[i])+solve(mask|(1<<i)));
            for(int all:adj.get(i)){
                inDegree[all]++;
            }
        }
        return dp[mask]=max;
    }

    private void calcInDegree(int node){
        for(int all:adj.get(node)){
            inDegree[all]++;
        }
    }
}