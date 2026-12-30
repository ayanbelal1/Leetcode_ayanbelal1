class Solution {
    int n,m;
    int []nums;
    int[][] queries;
    public int minZeroArray(int[] nums, int[][] queries) {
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
        if(allZero) return 0;

        int low=0,high=m-1;
        int min=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(perform(mid)){
                min=mid+1;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return min;
    }
    private boolean perform(int i){

        long []helper=new long[n];
        for(int x=0;x<=i;x++){
            int l=queries[x][0];
            int r=queries[x][1];
            int toDo=queries[x][2];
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