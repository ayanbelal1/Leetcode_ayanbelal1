class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch>='a'&&ch<='z'){
                sb.append(ch);
            }
            else{
                int shift=ch-'0';
                char from=s.charAt(i-1);
                char replacement=(char)(from+shift);
                sb.append(replacement);
            }
        }
        return sb.toString();
    }
}