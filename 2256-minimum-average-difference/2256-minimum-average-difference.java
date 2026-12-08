class Solution {
    long []prefix;
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        prefix=new long[n];
        long ans=(int)1e9;
        long idx=n;

        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        for(int i=0;i<n;i++){
            long pre=prefix[i]/(i+1);
            long post=0;
            if(n-i-1!=0){
                post=(prefix[n-1]-prefix[i])/(n-i-1);
            }

            if(ans>=Math.abs(pre-post)){
                idx=(ans==Math.abs(pre-post))?idx:i;
                ans=Math.abs(pre-post);
            }
        }
        return (int)idx;
    }
}