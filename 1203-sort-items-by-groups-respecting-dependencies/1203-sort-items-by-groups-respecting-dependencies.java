class Solution {
    int []inDegree,grpInDegree,group,ans;
    int v,len;
    Queue<Integer>q;
    ArrayList<ArrayList<Integer>>adj,grpAdj,finalAns;
    ArrayList<Integer>ans1,ans2;

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        v=n;
        len=group.length;
        this.group=group;
        q=new ArrayDeque<>();
        ans1=new ArrayList<>();
        ans2=new ArrayList<>();
        adj=new ArrayList<>();
        grpAdj=new ArrayList<>();
        finalAns=new ArrayList<>();
        inDegree=new int[v];
        ans=new int[v];


        int temp=m;
        for(int i=0;i<len;i++){
            if(group[i]==-1){
                group[i]=temp;
                temp++;
            }

        }

        grpInDegree=new int[temp];

        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++){
            for(int all:beforeItems.get(i)){
                adj.get(all).add(i);
            }
        }

        for(int i=0;i<temp;i++){
            grpAdj.add(new ArrayList<>());
        }
        for(int i=0;i<v;i++){
            int belongTo=group[i];
            for(int all:beforeItems.get(i)){
                int allBelongTo=group[all];
                if(belongTo!=allBelongTo){
                    grpAdj.get(allBelongTo).add(belongTo);
                }
            } 
        }

        for(int i=0;i<v;i++){
            indegree(i,adj);
        }
        for(int i=0;i<temp;i++){
            grpIndegree(i,grpAdj);
        }
        
        for(int i=0;i<v;i++){
            if(inDegree[i]==0){
                q.add(i);
            }
        }
        bfs1();
        q.clear();

        for(int i=0;i<temp;i++){
            if(grpInDegree[i]==0){
                q.add(i);
            }
        }
        bfs2();

        if(ans1.size()!=n||ans2.size()!=temp){
            return new int[0];
        }

        for(int i=0;i<temp;i++){
            finalAns.add(new ArrayList<>());
        }

        for(int i=0;i<ans1.size();i++){
            int num=ans1.get(i);
            int assignedGrp=group[num];
            finalAns.get(assignedGrp).add(num);
        }

        int itr=0;
        for(int all:ans2){
            for(int nums:finalAns.get(all)){
                ans[itr]=nums;
                itr++;
            }
        }
        return ans;
    }

    private void bfs1(){
        while(!q.isEmpty()){
            int u=q.remove();
            ans1.add(u);
            for(int all:adj.get(u)){
                inDegree[all]--;
                if(inDegree[all]==0){
                    q.add(all);
                }
            }
        }
    }
    private void bfs2(){
        while(!q.isEmpty()){
            int u=q.remove();
            ans2.add(u);
            for(int all:grpAdj.get(u)){
                grpInDegree[all]--;
                if(grpInDegree[all]==0){
                    q.add(all);
                }
            }
        }
    }

    private void indegree(int node,ArrayList<ArrayList<Integer>>adj){

        for(int all:adj.get(node)){
            inDegree[all]++;
        }
    }

    private void grpIndegree(int node,ArrayList<ArrayList<Integer>>grpAdj){

        for(int all:grpAdj.get(node)){
            grpInDegree[all]++;
        }
    }
}