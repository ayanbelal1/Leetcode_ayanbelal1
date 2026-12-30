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
        TreeMap<Long,Integer>helper=new TreeMap<>();
        for(int x:nums){
            long l=(long)x-k;
            long r=(long)x+k;
            helper.put(l,helper.getOrDefault(l,0)+1);
            helper.put(r+1,helper.getOrDefault(r+1,0)-1);
            helper.putIfAbsent((long)x,0);
        }
        int maxFreq=(int)-1e9;
        int prev=0;
        for(long i:helper.keySet()){
            prev+=helper.get(i);
            int originalFreq=(i>=Integer.MIN_VALUE&&i<=Integer.MAX_VALUE&&map.containsKey((int)i))?map.get((int)i):0;
            int totalFreq=Math.min(prev,originalFreq+numOperations);
            maxFreq=Math.max(maxFreq,totalFreq);
        }
        return maxFreq;
    }
}