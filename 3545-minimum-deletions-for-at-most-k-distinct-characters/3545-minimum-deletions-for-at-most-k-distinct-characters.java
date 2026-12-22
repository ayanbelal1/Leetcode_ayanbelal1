class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int ans=0;
        if(map.size()==k) return ans;
        while(map.size()>k){
            int min=(int)1e9;
            Character potentialKey=null;
            for(char key:map.keySet()){
                int value=map.get(key);
                if(value<min){
                    min=value;
                    potentialKey=key;
                }
            }
            if (map.containsKey(potentialKey)){
                int val=map.remove(potentialKey);
                ans+=val;
            }
        }
        return ans;
    }
}