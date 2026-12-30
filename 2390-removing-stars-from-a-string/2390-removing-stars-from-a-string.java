class Solution {
    public String removeStars(String s) {
        ArrayDeque<Character>dq=new ArrayDeque<>();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(ch=='*'){
                dq.pop();
            }
            else dq.push(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(char ch:dq){
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}