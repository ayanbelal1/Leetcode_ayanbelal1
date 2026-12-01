class Solution {
    int []dr={-1,1,0,0};
    int []dc={0,0,-1,1};
    int n;
    int m;
    boolean [][]visited;

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        n=image.length;
        m=image[0].length;

        visited=new boolean[n][m];
        dfs(sr,sc,color,image);

        return image;
    }

    private void dfs(int i,int j,int color,int [][]image){
        
        int temp=image[i][j];
        image[i][j]=color;
        visited[i][j]=true;

        for(int t=0;t<4;t++){
            int newI=i+dr[t];
            int newJ=j+dc[t];
            
            if(newI>=0 && newI<n && newJ>=0 && newJ<m&&!visited[newI][newJ]&& image[newI][newJ]==temp){
                dfs(newI,newJ,color,image);
            }
        }
    }
}