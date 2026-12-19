class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String first=words[0];
        if(first.charAt(0)!=s.charAt(0)) return false;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            sb.append(words[i]);
            if(sb.length()>s.length()) return false;
            
            for(int j=sb.length()-words[i].length();j<sb.length();j++) {
                if(sb.charAt(j)!=s.charAt(j)) {
                    return false;
                }
            }
            if(sb.length()==s.length()) {
                return true;
            }
        }
        return false;
    }
}