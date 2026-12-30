class Solution {
    public int longestPalindrome(String s) {
        char []arr=s.toCharArray();
        HashSet<Character>set=new HashSet<>();
        int ans=0;
        for(char ch:arr){
            if(set.contains(ch)){
                set.remove(ch);
                ans+=2;
            }
            else{
                set.add(ch);
            }
        }
        return ans==s.length()?ans:ans+1;
    }
}