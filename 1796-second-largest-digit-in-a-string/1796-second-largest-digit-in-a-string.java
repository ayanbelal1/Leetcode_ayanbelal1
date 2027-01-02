class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int max=-1,secondMax=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                if(max<(ch-'0')){
                    secondMax=max;
                    max=(ch-'0');
                }
                else if(secondMax<(ch-'0')&&(ch-'0')!=max){
                    secondMax=(ch-'0');
                }
            }
        }
        return secondMax==max?-1:secondMax;
    }
}