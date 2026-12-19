class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        String first=words[0];
        if(first.charAt(0)!=s.charAt(0)) return false;
        StringBuilder sb=new StringBuilder();
        String []prefixStr=new String[n];
        sb.append(words[0]);
        prefixStr[0]=sb.toString();
        for(int i=1;i<n;i++){
            prefixStr[i]=sb.append(words[i]).toString();
        }
        for(int i=0;i<n;i++){
            if(prefixStr[i].equals(s)){
                return true;
            }
        }
        return false;
    }
}