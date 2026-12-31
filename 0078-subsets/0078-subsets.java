class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
        List<List<Integer>>ans=new ArrayList<>(1<<n);
        int totalSubset=1<<n;
        for(int num=0;num<=totalSubset-1;num++){
            List<Integer>al=new ArrayList<>();
            for(int i=0;i<n;i++){
                if((num&(1<<i))!=0){
                    al.add(nums[i]);
                }
            }
            ans.add(al);
        }
        return ans;
    }
}