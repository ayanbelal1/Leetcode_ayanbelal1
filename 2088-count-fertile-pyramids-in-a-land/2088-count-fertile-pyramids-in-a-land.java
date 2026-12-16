class Solution {
    int n,m;
    int [][]grid,dp;
    public int countPyramids(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        this.grid=grid;

        dp=new int[n][m];
        for(int i=0;i<m;i++){
            dp[0][i]=grid[0][i];
        }
        for(int i=0;i<n;i++){
            dp[i][0]=grid[i][0];
            dp[i][m-1]=grid[i][m-1];
        }

        int ans=0;
        countPyramid();
        ans+=countNumberOfPyramid();
        reverseGrid();

        for(int []row:dp){
            Arrays.fill(row,0);
        }

        for(int i=0;i<m;i++){
            dp[0][i]=grid[0][i];
        }
        for(int i=0;i<n;i++){
            dp[i][0]=grid[i][0];
            dp[i][m-1]=grid[i][m-1];
        }
        countPyramid();
        ans+=countNumberOfPyramid();
        return ans;
    }
    private void countPyramid(){

        for(int i=1;i<n;i++){
            for(int j=1;j<m-1;j++){
                if(grid[i][j]==1){
                    dp[i][j]=Math.min(Math.min(dp[i-1][j],dp[i-1][j-1]),dp[i-1][j+1])+1;
                }
            }
        }
    }

    private int countNumberOfPyramid(){
        int ansCount=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(dp[i][j]!=0){
                    ansCount+=dp[i][j]-1;
                }
            }
        }
        return ansCount;
    }

    private void reverseGrid(){
        int i=0,x=n-1;
        while(i<x){
            int []temp=grid[i];

            grid[i]=grid[x];
            grid[x]=temp;
            x--;
            i++;
        }
    }
}