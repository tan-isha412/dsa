class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if(bloomDay.length<m*k) return -1;
        int minm=Integer.MAX_VALUE,maxm=-1;
        for(int b:bloomDay)
        {
            minm=Math.min(minm,b);
            maxm=Math.max(maxm,b);
        }
        int ans=-1;
        while(minm<=maxm)
        {
            int mid=minm+(maxm-minm)/2;
            if(canMake(bloomDay,m,k,mid))
            {
                ans=mid;
                maxm=mid-1;
            }
            else
                minm=mid+1;
        }
        return ans;
    }
    private boolean canMake(int[] bloomDay,int m,int k,int mid)
    {
        int cnt=0;
        int bouq=0;
        for(int b:bloomDay)
        {
            if(b<=mid)
                cnt++;
            else
                cnt=0;
            if(cnt==k)
            {
                cnt=0;
                bouq++;
            }
        }
        return bouq>=m;
    }
}