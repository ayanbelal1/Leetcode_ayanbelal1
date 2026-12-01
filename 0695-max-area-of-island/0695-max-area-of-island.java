class Solution {
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};
    int n;
    int m;
    boolean [][]visited;
    int [][]grid;
    int count;

    public int maxAreaOfIsland(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        this.grid=grid;
        visited=new boolean[n][m];
        int max=0;
        count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(!visited[i][j]&&grid[i][j]==1){
                    count=0;
                    dfs(i,j);
                    max=Math.max(max,count);
                }
            }
        }
        return max;
    }

    private void dfs(int i,int j){

        visited[i][j]=true;
        count++;

        for(int t=0;t<4;t++){
            int newI=i+dr[t];
            int newJ=j+dc[t];
            
            if(newI>=0 && newI<n && newJ>=0 && newJ<m&&!visited[newI][newJ]&&grid[newI][newJ]==1){
                dfs(newI,newJ);
            }
        }
    }
}