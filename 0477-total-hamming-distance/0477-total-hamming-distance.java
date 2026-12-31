class Solution {
    public int totalHammingDistance(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int num=nums[i]^nums[j];
                int ctr=Integer.bitCount(num);
                ans+=ctr;
            }
        }
        return ans;
    }
}