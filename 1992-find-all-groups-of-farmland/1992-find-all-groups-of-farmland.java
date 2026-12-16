class Solution {
    int n,m,ei,ej;
    int [][]land,dir;
    boolean [][]visited;
    public int[][] findFarmland(int[][] land) {
        n=land.length;
        m=land[0].length;
        this.land=land;
        visited=new boolean[n][m];
        dir=new int [][]{{0,1},{1,0}};

        ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1&&!visited[i][j]){
                    ArrayList<Integer>ansCoordinate=new ArrayList<>();
                    int si=i,sj=j;
                    ei=i;
                    ej=j;
                    dfs(i,j);
                    ansCoordinate.add(si);
                    ansCoordinate.add(sj);
                    ansCoordinate.add(ei);
                    ansCoordinate.add(ej);
                    ans.add(ansCoordinate);
                }
            }
        }
        int size=ans.size();
        int [][]ansMatrix=new int[size][4];
        int i=0;
        for(ArrayList<Integer>all:ans){
            int j=0;
            for(int coordinates:all){
                ansMatrix[i][j]=coordinates;
                j++;
            }
            i++;
        }
        return ansMatrix;
    }
    private void dfs(int i,int j){
        
        visited[i][j]=true;
        ei=Math.max(ei,i);
        ej=Math.max(ej,j);
        for(int []all:dir){
            int newI=all[0]+i;
            int newJ=all[1]+j;

            if(newI<n&&newJ<m &&!visited[newI][newJ]&&land[newI][newJ]==1){
                dfs(newI,newJ);
            }
        }
    }
}