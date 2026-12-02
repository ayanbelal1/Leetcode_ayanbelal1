class Solution {
    int n,m;
    Queue<int[]>q;
    int [][]distance,isWater;
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};

    public int[][] highestPeak(int[][] isWater) {
        n=isWater.length;
        m=isWater[0].length;
        this.isWater=isWater;

        q=new ArrayDeque<>();
        distance = new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(isWater[i][j]==1){
                    q.add(new int[]{i,j});
                    distance[i][j]=0;
                }
                else distance[i][j] = -1;
            }
        }


        bfs();
        return distance;
    }

    private void bfs(){

        while(!q.isEmpty()){
            int []val=q.remove();

            for(int i=0;i<4;i++){
                int newI=val[0]+dr[i];
                int newJ=val[1]+dc[i];

                if(newI>=0&&newI<n&&newJ>=0&&newJ<m &&distance[newI][newJ]==-1){
                    distance[newI][newJ]=distance[val[0]][val[1]]+1;
                    q.add(new int[]{newI,newJ});
                }
            }
        }
    }
}