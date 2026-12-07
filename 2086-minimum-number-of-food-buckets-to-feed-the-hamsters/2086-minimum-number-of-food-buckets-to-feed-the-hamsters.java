class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int ans=0;
        char []sb=hamsters.toCharArray();

        for(int i=0;i<n-2;i++){
            if(sb[i]=='H'&&sb[i+1]=='H'&&sb[i+2]=='H'){
                return -1;
            }
        }
        if(n>=2 && ((sb[0]=='H'&&sb[1]=='H')||(sb[n-1]=='H'&&sb[n-2]=='H'))){
            return -1;
        }

        for(int i=0;i<n;i++){
            char ch=sb[i];
            if(i==0&&ch=='H'&&i+1<n&&sb[i+1]=='.'){
                sb[i+1]='B';
                ans++;
            }
            if(i-1>=0&& sb[i-1]!='B'){
                if(ch=='H'){
                    if((i+1==n||sb[i+1]!='.')&& sb[i-1]=='.'){
                        sb[i-1]='B';
                        ans++;
                    }
                    else{
                        if(i+1<n&&sb[i+1]=='.'){
                            sb[i+1]='B';
                            ans++;
                        }
                    }
                }
            }
        }
        return ans==0?sb[0]=='H'?-1:0:ans;
    }
}