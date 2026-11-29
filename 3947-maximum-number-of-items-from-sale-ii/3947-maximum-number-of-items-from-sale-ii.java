class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;

        int ans=0;
        int minPrice=(int)1e9;
        int []factorFreqCt=new int[n+1];
        for(int []row:items){
            int factor=row[0];
            int price=row[1];
            factorFreqCt[factor]++;
            minPrice=Math.min(price,minPrice);
        }
        
        int []totalCount=new int[n+1];
        for(int factor=1;factor<=n;factor++){
            for(int k=factor;k<=n;k+=factor){
                totalCount[factor]+=factorFreqCt[k];
            }
        }

        ArrayList<int[]>store=new ArrayList<>();

        for(int []row:items){
            int factor=row[0];
            int price=row[1];
            int count=totalCount[factor]-1;

            if(count>0 && price<2*minPrice){
                store.add(new int[]{count,price});
            }
        }
        
        store.sort((a,b)->{
            return Integer.compare(a[1],b[1]);
        });

        for(int []row:store){
            int count=row[0];
            int price=row[1];

            int canTake=Math.min(budget/price,count);
            ans+=(canTake*2);
            budget-=(canTake*price);

        }

        ans+=(budget/minPrice); 

        return ans;
    }
}