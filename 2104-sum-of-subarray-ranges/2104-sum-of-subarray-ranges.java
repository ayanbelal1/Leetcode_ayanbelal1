class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long sum=0;
        for(int i=0;i<n;i++){
            long max=(long)-1e9-11;
            long min=(long)+1e9+11;
            for(int j=i;j<n;j++){
                max=Math.max(max,(long)nums[j]);
                min=Math.min(min,(long)nums[j]);
                sum+=max-min;
            }
        }
        return sum;
    }
}