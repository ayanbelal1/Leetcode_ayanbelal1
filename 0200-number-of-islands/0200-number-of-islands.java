class Solution {
    int n,m,count;
    boolean [][]visited;
    int[] dr = {-1,1,0,0};
    int[] dc = {0,0,-1,1};
    char [][]grid;

    public int numIslands(char[][] grid) {
        n=grid.length;
        m=grid[0].length;
        this.grid=grid;
        count=0;

        visited=new boolean[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1' &&!visited[i][j]){
                    dfs(i,j);
                    count++;
                }
            }
        }
        return count;
    }

    private void dfs(int i,int j){

        visited[i][j]=true;

        for(int t=0;t<4;t++){
            int newI=i+dr[t];
            int newJ=j+dc[t];

            if(newI>=0&&newI<n&&newJ>=0&&newJ<m&&!visited[newI][newJ]&&grid[newI][newJ]=='1'){
                dfs(newI,newJ);
            }
        }
    }
}