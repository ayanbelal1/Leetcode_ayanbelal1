class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int []freq=new int[26];
        int i=0,j=0,maxLen=1,maxFreq=0;
        while(j<n){
            char ch=s.charAt(j);
            int idx=ch-'A';
            freq[idx]++;
            maxFreq=Math.max(maxFreq,freq[idx]);
            if((j-i+1)-maxFreq<=k){
                maxLen=Math.max(maxLen,j-i+1);
            }
            else{
                while((j-i+1)-maxFreq>k){
                    int rIdx=s.charAt(i)-'A';
                    freq[rIdx]--;
                    int max=0;
                    for(int x=0;x<26;x++){
                        max=Math.max(max,freq[x]);
                    }
                    maxFreq=max;
                    i++;
                }
            }
            j++;
        }
        return maxLen;
    }
}