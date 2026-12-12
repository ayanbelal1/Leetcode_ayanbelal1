class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;

        Integer []arr=new Integer[n];
        for (int i=0;i<n;i++){
            arr[i]=nums[i];
        }

        Arrays.sort(arr,(a,b)->Integer.compare(Math.abs(a),Math.abs(b)));

        return (Math.abs((long)(arr[n-1])*(long)(arr[n-2])))*(int)1e5;
    }
}