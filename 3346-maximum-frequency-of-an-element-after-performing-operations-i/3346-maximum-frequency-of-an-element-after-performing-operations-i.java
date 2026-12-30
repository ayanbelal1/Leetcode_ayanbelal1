class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        int max=0;
        int min=(int)1e9;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:nums){
            map.put(x,map.getOrDefault(x,0)+1);
            max=Math.max(max,x);
            min=Math.min(min,x);
        }
        int diffMax=max+k;
        int diffMin=min-k;
        int maxSize=diffMax+Math.abs(diffMin)+1;
        int offset=Math.max(0,-diffMin);
        int []helper=new int[maxSize];
        for(int x:nums){
            int l=x-k+offset;
            int r=x+k+offset;
            helper[l]+=1;
            if(r+1<maxSize) helper[r+1]-=1;
        }
        int maxFreq=(int)-1e9;
        for(int i=1;i<maxSize;i++){
            helper[i]+=helper[i-1];
            int originalFreq=(map.containsKey(i-offset))?map.get(i-offset):0;
            int totalConversionsRequired=helper[i]-originalFreq;
            int maxOp=Math.min(totalConversionsRequired,numOperations);
            int totalFreq=maxOp+originalFreq;
            maxFreq=Math.max(maxFreq,totalFreq);
        }
        return maxFreq;
    }
}