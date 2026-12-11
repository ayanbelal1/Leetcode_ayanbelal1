class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();

        if(n>m) return false;

        int []pre,post;
        pre=new int[n];
        post=new int[n];

        Arrays.fill(pre,-1);
        Arrays.fill(post,-1);

        int j=0;
        for(int i=0;i<m;i++){
            char ch1=s.charAt(j);
            char ch2=t.charAt(i);
            if(ch1==ch2){
                pre[j]=i;
                j++;
            }
            if(j>=n) break;
        }
        if(j==n) return true;

        j=n-1;
        for(int i=m-1;i>=0;i--){
            char ch1=s.charAt(j);
            char ch2=t.charAt(i);
            if(ch1==ch2){
                post[j]=i;
                j--;
            }
            if(j>=n) break; 
        }

        for(int i=0;i<n;i++){
            boolean checkLeft=(i==0||pre[i-1]!=-1);
            boolean checkRight=(i==n-1||post[i+1]!=-1);

            if(checkLeft&&checkRight){

                int l=(i-1<0)?-1:pre[i-1];
                int r=(i+1>=n)?m:post[i+1];

                if(r-l>1){
                    return true;
                }
            }
        }
        return false;
    }
}