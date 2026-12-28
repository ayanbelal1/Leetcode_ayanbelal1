class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int []helper=new int[n];
        for(int i=0;i<n;i++){
            if(lights[i]!=0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n-1,i+lights[i]);
                helper[l]+=1;
                if(r+1<n) helper[r+1]-=1;
            }
        }
        // for(int i=0;i<n;i++){
        //     System.out.print(helper[i]+" ");
        // }
        System.out.println();
        for(int i=1;i<n;i++){
            helper[i]+=helper[i-1];
        }

        // for(int i=0;i<n;i++){
        //     System.out.print(helper[i]+" ");
        // }
        // System.out.println();
        int ans=0,cummSum=0;
        for(int i=0;i<n;i++){
            if(helper[i]==0){
                ans++;
                if(i+1<n) helper[i+1]=1;
                helper[i]=1;
                if(i+2<n) helper[i+2]=1;
            }
        }
        return ans;
    }
}