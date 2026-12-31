class Solution {
    public int[] singleNumber(int[] nums) {
        int num=0;
        for(int x:nums){
            num^=x;
        }
        int temp=(num&(num-1))^num;
        int ans1=0;
        int ans2=0;
        for(int x:nums){
            if((x&temp)!=0){
                ans1^=x;
            }
            else{
                ans2^=x;
            }
        }
        return new int[]{ans1,ans2};
    }
}