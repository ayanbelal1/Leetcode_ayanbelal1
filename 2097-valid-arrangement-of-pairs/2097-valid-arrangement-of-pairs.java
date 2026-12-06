class Solution {
    HashMap<Integer,ArrayList<Integer>>adj;
    HashMap<Integer,Integer>inDegree,outDegree;
    int size,start,n;

    public int[][] validArrangement(int[][] pairs) {

        n=pairs.length;
        adj=new HashMap<>();
        inDegree=new HashMap<>();
        outDegree=new HashMap<>();
        start=-1;

        for(int []all:pairs){
            int u=all[0];
            int v=all[1];

            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);
        }

        size=adj.size();

        calcDegree();

        for(int key:adj.keySet()){
            if(outDegree.getOrDefault(key,0)-inDegree.getOrDefault(key,0)==1){
                start=key;
                break;
            }
        }
        if(start==-1){
            start=pairs[0][0];
        }

        ArrayList<Integer>ansList=new ArrayList<>();
        dfs(start,ansList);
        Collections.reverse(ansList);

        int [][]ans=new int [n][2];
        int itr=0;
        for(int i=0;i<n;i++){
            int u=ansList.get(itr);
            int v=ansList.get(itr+1);
            ans[i][0]=u;
            ans[i][1]=v;
            itr++;
        }

        return ans;
    }


    private void dfs(int key, ArrayList<Integer>ansList){
        while(adj.containsKey(key) && !adj.get(key).isEmpty()){
            int next=adj.get(key).remove(adj.get(key).size()-1);
            dfs(next,ansList);
        }
        ansList.add(key);
    }

    private void calcDegree(){
        for(Map.Entry<Integer,ArrayList<Integer>>entry:adj.entrySet()){
            int u=entry.getKey();
            ArrayList<Integer>val=entry.getValue();

            outDegree.put(u,val.size());

            for(int temp:val){
                inDegree.put(temp,inDegree.getOrDefault(temp,0)+1);
            }
        }
    }
}