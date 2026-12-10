class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer>find=new HashMap<>();
        
        int itr=0;
        for(int x:nums){
            find.put(x,itr);
            itr++;
        }

        for(int []temp:operations){
            int from=temp[0];
            int to=temp[1];

            int index=find.remove(from);
            nums[index]=to;
            find.put(to, index);
        }

        return nums;
    }
}