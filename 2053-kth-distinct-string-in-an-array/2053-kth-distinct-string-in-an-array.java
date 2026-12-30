class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String>set=new HashSet<>();
        HashSet<String>setDup=new HashSet<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            String s=arr[i];
            if(set.contains(s)){
                if(set.remove(s)){
                    setDup.add(s);
                }
            }
            if(setDup.contains(s)){
                continue;
            }
            else{
                set.add(s);
            }
        }
        int size=set.size();
        int count=0;
        if(size<k) return "";
        for(int i=0;i<n;i++){
            String s=arr[i];
            if(set.contains(s)){
                count++;
                if(k==count){
                    return arr[i];
                }
            }
        }
        return "";
    }
}