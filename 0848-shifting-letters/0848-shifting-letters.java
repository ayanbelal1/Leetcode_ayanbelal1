class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n=s.length();
        long []helper=new long[n];
        long []arr=new long[n];
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            long val=ch-'a';
            arr[i]=val;
        }
        for(int i=0;i<n;i++){
            int l=0;
            int r=i;
            long plusOrMinus=(long)shifts[i];
            helper[l]+=plusOrMinus;
            if(r+1<n) helper[r+1]-=plusOrMinus;
        }
        for(int i=1;i<n;i++){
            helper[i]+=helper[i-1];
            arr[i]+=helper[i];
        }
        arr[0]+=helper[0];
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            long shifted=((arr[i]%26)+26)%26;
            char ch=(char)('a'+(shifted));
            sb.append(ch);
        }
        return sb.toString();
    }
}