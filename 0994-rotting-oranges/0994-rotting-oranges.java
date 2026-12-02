class Solution {
    int n,m,freshCount,zeroCount;
    Queue<Integer>qi,qj;
    int [][]distance,grid;
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};

    public int orangesRotting(int[][] grid) {
        n=grid.length;
        m=grid[0].length;
        this.grid=grid;
        freshCount=0;
        zeroCount=0;

        qi=new ArrayDeque<>();
        qj=new ArrayDeque<>();
        distance = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    qi.add(i);
                    qj.add(j);
                }
                else distance[i][j] = -1;
                if(grid[i][j]==1) freshCount++;
                if(grid[i][j]==0) zeroCount++;
            }
        }
        if(zeroCount==n*m) return 0;

        bfs();
        int max=-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                max=Math.max(max,distance[i][j]); 
            }
        }
        return freshCount>0?-1:max;
    }

    private void bfs(){

        while(!qi.isEmpty()){
            int u=qi.remove();
            int v=qj.remove();

            for(int i=0;i<4;i++){
                int newI=u+dr[i];
                int newJ=v+dc[i];

                if(newI>=0&&newI<n&&newJ>=0&&newJ<m &&distance[newI][newJ]==-1&&grid[newI][newJ]!=0){
                    distance[newI][newJ]=distance[u][v]+1;
                    qi.add(newI);
                    qj.add(newJ);
                    freshCount--;
                }
            }
        }
    }
}