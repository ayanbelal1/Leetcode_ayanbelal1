class Solution {
    int n,m;
    int []nums;
    int[][] queries;
    public boolean isZeroArray(int[] nums, int[][] queries) {
        n=nums.length;
        m=queries.length;
        this.nums=nums;
        this.queries=queries;

        boolean allZero=true;
        for(int v:nums){
            if(v!=0){
                allZero=false;
                break;
            }
        }
        if(allZero) return true;
        
        return perform();
    }
    private boolean perform(){

        long []helper=new long[n];
        for(int x=0;x<m;x++){
            int l=queries[x][0];
            int r=queries[x][1];
            int toDo=1;
            helper[l]+=toDo;
            if(r+1<n) helper[r+1]-=toDo; 
        }

        for(int x=0;x<n;x++){
            if(x-1>=0) helper[x]+=helper[x-1];
            if(nums[x]>helper[x]) return false;
        }
        return true;
    }
}