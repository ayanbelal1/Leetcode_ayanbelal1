class Solution {
    static final int MOD=(int)1e9+7;
    public int maximumPowerValue(int n) {
        if(n==1) return 1;
        int low=1,high=n-1;
        while(low<high){
            int mid=low+((high-low)>>1);
            double a=(n-mid)*Math.log(mid);
            double b=(n-mid-1)*Math.log(mid+1);
            if(a<b){
                low=mid+1;
            }
            else{
                high=mid;
            }
        }
        return (int)power(low,n-low);
    }
    private long power(long a,long b){
        long ans=1;
        while(b>0){
            if((b&1)==1){
                ans=(ans*a)%MOD;
            }
            a=(a*a)%MOD;
            b>>=1;
        }
        return ans;
    }
}