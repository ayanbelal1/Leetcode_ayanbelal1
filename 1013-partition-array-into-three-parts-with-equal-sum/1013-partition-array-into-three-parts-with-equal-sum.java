class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        if(sum%3!=0) return false;
        int toMake=sum/3;
        int j=0,currSum=0,n=arr.length;
        int ct=0;
        while(j<n){
            currSum+=arr[j];
            if(currSum==toMake){
                ct++;
                currSum=0;
            }
            if(ct==2&&j<n-1) return true;
            j++;
        }
        return false;
    }
}