class Solution {
    int n;
    int [][]combined;
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        n=bobValues.length;
        combined=new int[n][2];
        for(int i=0;i<n;i++){
            combined[i][0]=aliceValues[i];
            combined[i][1]=bobValues[i];
        }
        Arrays.sort(combined,(a,b)->{
            return Integer.compare(b[0]+b[1],a[0]+a[1]);
        });
        int aliceScore=0,bobScore=0;
        boolean isAliceChance=true;
        for(int i=0;i<n;i++){
            aliceScore+=(isAliceChance)?combined[i][0]:0;
            bobScore+=(!isAliceChance)?combined[i][1]:0;
            isAliceChance=!isAliceChance;
        }
        return aliceScore-bobScore==0?0:aliceScore-bobScore<0?-1:1;
    }
}