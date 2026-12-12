class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;

        long max=(int)-1e9;
        long secondMax=(int)-1e9;

        for (int i=0;i<n;i++){
            if(max<=Math.abs((long)nums[i])){
                secondMax=max;
                max=Math.abs((long)nums[i]);   
            }
            else if(max>Math.abs(nums[i])){
                secondMax=secondMax<Math.abs((long)nums[i])?Math.abs((long)nums[i]):secondMax;
            }
        }

        return max*secondMax*(long)1e5;
    }
}