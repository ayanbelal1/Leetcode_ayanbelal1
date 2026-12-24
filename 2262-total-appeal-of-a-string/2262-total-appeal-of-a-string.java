class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int []strIdx=new int[26];
        Arrays.fill(strIdx,-1);
        long ans=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int idx=ch-'a';
            ans+=(long)(i-strIdx[idx])*(n-i);
            strIdx[idx]=i;
        }
        return ans;
    }
}