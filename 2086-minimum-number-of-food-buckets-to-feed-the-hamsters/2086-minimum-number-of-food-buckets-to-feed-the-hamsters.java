class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        int ans=0;
        StringBuilder sb=new StringBuilder(hamsters);

        for(int i=0;i<n-2;i++){
            if(sb.charAt(i)=='H'&&sb.charAt(i+1)=='H'&&sb.charAt(i+2)=='H'){
                return -1;
            }
        }
        if(n>=2 && ((sb.charAt(0)=='H'&&sb.charAt(1)=='H')||(sb.charAt(n-1)=='H'&&sb.charAt(n-2)=='H'))){
            return -1;
        }

        for(int i=0;i<n;i++){
            char ch=sb.charAt(i);
            if(i==0&&ch=='H'&&i+1<n&&sb.charAt(i+1)=='.'){
                sb.setCharAt(i+1,'B');
                ans++;
            }
            if(i-1>=0&& sb.charAt(i-1)!='B'){
                if(ch=='H'){
                    if((i+1==n||sb.charAt(i+1)!='.')&& sb.charAt(i-1)=='.'){
                        sb.setCharAt(i-1,'B');
                        ans++;
                    }
                    else{
                        if(i+1<n&&sb.charAt(i+1)=='.'){
                            sb.setCharAt(i+1,'B');
                            ans++;
                        }
                    }
                }
            }
        }
        return ans==0?sb.charAt(0)=='H'?-1:0:ans;
    }
}