class Solution {
    int []prefix,postfix;
    int n;
    public int longestArithmetic(int[] nums) {
        n=nums.length;
        if (n<=2) return n;

        prefix=new int[n];
        postfix=new int[n];

        int prevDiff=0,seq=1;
        prefix[0]=1;
        for(int i=1;i<n;i++){
            int diff=nums[i]-nums[i-1];
            if (i==1||diff==prevDiff) {
                seq++;
            }
            else{
                seq=2;
            }
            prevDiff=diff;
            prefix[i]=seq;
        }

        prevDiff=0;
        seq=1;
        postfix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            int diff=nums[i+1]-nums[i];
            if(i==n-2||diff==prevDiff){
                seq++;
            }
            else{
                seq=2;
            }
            prevDiff=diff;
            postfix[i]=seq;
        }

        int max=1;
        for (int i=0;i<n;i++) {
            max=Math.max(max,prefix[i]);
            max=Math.max(max,postfix[i]);
        }
        max=Math.max(max,Math.min(n,postfix[1]+1));
        max=Math.max(max,Math.min(n,prefix[n-2]+1));

        for(int i=1;i<n-1;i++){
            int temp=nums[i];

            if(i+2<n){
                long rightStep=(long)nums[i+2]-(long)nums[i+1];
                nums[i]=(int)((long)nums[i+1]-rightStep);
                max=Math.max(max,postfix[i+1]+1);
            }else{
                max=Math.max(max,2);
            }
            nums[i]=temp;

            if(i>=2){
                long leftStep=(long)nums[i-1]-(long)nums[i-2];
                nums[i]=(int)((long)nums[i-1]+leftStep);
                max=Math.max(max,prefix[i-1]+1);
            }else{
                max=Math.max(max,2);
            }
            nums[i]=temp;

            long is=(long)nums[i+1]-(long)nums[i-1];
            if(is%2==0){
                long stepCt=is/2;
                long numToBe=(long)nums[i-1]+stepCt;
                nums[i]=(int)numToBe;

                long diff1=(long)nums[i]-(long)nums[i-1];
                long diff2=(long)nums[i+1]-(long)nums[i];

                if(diff1==stepCt&&diff2==stepCt){
                    int left=(i>=2&&(long)nums[i-1]-(long)nums[i-2]==stepCt)?prefix[i-1]+1:2;
                    int right=(i+2<n&&(long)nums[i+2]-(long)nums[i+1]==stepCt)?postfix[i+1]+1:2;
                    max=Math.max(max,left+right-1);
                }
                nums[i]=temp;
            }
        }

        return max;
    }
}