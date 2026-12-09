class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxm=-1;
        for(int p:piles)
            maxm=Math.max(maxm,p);
        int minm=1,ans=-1;
        while(minm<=maxm)
        {
            int mid=minm+(maxm-minm)/2;
            if(canEat(piles,mid,h))
            {
                ans=mid;
                maxm=mid-1;
            }
            else
                minm=mid+1;
        }
        return ans;
    }
    private boolean canEat(int[] piles,int b,int h)
    {
        long hrs=0;
        for(int p:piles)
            hrs+=(p+b-1)/b;
        return hrs<=h;
    }
}