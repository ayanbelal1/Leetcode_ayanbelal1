class Solution {
    int n;
    int []nums;
    long max=100003;
    long mod=1000000007;

    public int smallestUniqueSubarray(int[] nums) {
        n=nums.length;
        this.nums=nums;

        int result=(int)1e9;
        int low=1;
        int high=n;
        while(low<=high){
            int mid=low+(high-low)/2;

            boolean find=check(mid);
            if(find){
                result=Math.min(result,mid);
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return result==(int)1e9?n:result;
    }

    private boolean check(int len){

        HashMap<Long,Integer>ctFreq=new HashMap<>();

        if(len==1){
            for(int num:nums){
                ctFreq.put((long)num,ctFreq.getOrDefault((long)num,0)+1);
            }

            for(int count:ctFreq.values()){
                if(count==1){
                    return true;
                }
            }

            return false;
        }
        int low=0;
        int high=0;
        long tempVal=0;

        long power=pow(max,len-1);

        while(high<n){
            long num=(long)nums[high];
            tempVal=((tempVal*max)+num)%mod;
           
            if(high-low+1<len){
                high++;
            }
            else {
                ctFreq.put(tempVal, ctFreq.getOrDefault(tempVal,0)+1);
                tempVal = (tempVal-(nums[low]*power)% mod+mod)%mod;
                low++;
                high++;
            }
        }

        for(int count:ctFreq.values()){
            if(count==1){
                return true;
            }
        }
        return false;
    }
    private long pow(long base, long exp) {
        long result = 1;

        while(exp>0) {
            if((exp&1)==1) {
                result=(result*base)%mod;
            }
            base=(base*base)%mod;
            exp>>=1;
        }
        return result;
    }
}