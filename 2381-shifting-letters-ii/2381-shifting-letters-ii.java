class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n=s.length();
        int []helper=new int[n];
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int val=ch-'a';
            arr[i]=val;
        }
        for(int []all:shifts){
            int l=all[0];
            int r=all[1];
            int plusOrMinus=all[2]==0?-1:1;
            helper[l]+=plusOrMinus;
            if(r+1<n) helper[r+1]-=plusOrMinus;
        }
        for(int i=1;i<n;i++){
            helper[i]+=helper[i-1];
        }
        for(int i=0;i<n;i++){
            arr[i]+=helper[i];
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int shifted=((arr[i]%26)+26)%26;
            char ch=(char)('a'+(shifted));
            sb.append(ch);
        }
        return sb.toString();
    }
}