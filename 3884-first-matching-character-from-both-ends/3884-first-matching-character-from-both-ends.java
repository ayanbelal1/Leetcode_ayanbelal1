class Solution {
    public int firstMatchingIndex(String s) {
        int ans=-1;
        int i=0;
        int n=s.length();
        int j=n-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                ans=i;
                return ans;
            }
            else{
                i++;
                j--;
            }
        }
        return ans;
    }
}