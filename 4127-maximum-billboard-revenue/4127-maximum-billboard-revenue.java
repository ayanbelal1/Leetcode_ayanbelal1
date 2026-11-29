import java.util.*;

class Solution {
    int n;
    int[] positions;
    int[] revenue;
    int boost;
    int gap;

    long[] dpLeft;
    long[] dpRight;

    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        n = revenue.length;
        this.positions = positions;
        this.revenue = revenue;
        this.boost = boost;
        this.gap = gap;

        dpLeft = new long[n+1];
        dpRight = new long[n + 1];

        Arrays.fill(dpLeft,-1);
        Arrays.fill(dpRight,-1);

        long ans = solveRight(0);

        for (int i=0;i<n;i++) {

            int leftEnd=upperBound(0,i,positions[i]-2*gap)-1;

            int rightStart=lowerBound(i+1,n,positions[i]+2*gap);

            long leftRevenue=solveLeft(leftEnd);

            long rightRevenue=solveRight(rightStart);

            long curr=(long)revenue[i]*boost+leftRevenue+rightRevenue;

            ans = Math.max(ans,curr);
        }

        return ans;
    }

    private long solveRight(int i) {

        if (i >= n) return 0;

        if (dpRight[i] != -1) return dpRight[i];

        long skip=solveRight(i+1);

        int next=lowerBound(i+1,n,positions[i]+gap);

        long take =revenue[i]+solveRight(next);

        return dpRight[i]=Math.max(take,skip);
    }

    private long solveLeft(int i) {

        if (i<0) return 0;

        if (dpLeft[i]!=-1) return dpLeft[i];

        long skip=solveLeft(i-1);

        int prev=upperBound(0,i,positions[i]-gap)- 1;

        long take=revenue[i]+solveLeft(prev);

        return dpLeft[i]=Math.max(take,skip);
    }

    private int lowerBound(int start, int end, int target) {

        int low =start;
        int high =end;

        while (low < high) {
            int mid =low+(high-low)/2;

            if (positions[mid] >= target)
                high=mid;
            else
                low=mid+1;
        }

        return low;
    }

    private int upperBound(int start, int end, int target) {

        int low =start;
        int high =end;

        while (low<high) {
            int mid=low+(high-low)/2;

            if (positions[mid]<=target)
                low=mid+1;
            else
                high=mid;
        }
        return low;
    }
}