class Solution {
    public int minTaps(int n, int[] ranges) {
        int[] maxR=new int[n+1];
        for(int i=0;i<=n;i++)
        {
            int l=Math.max(0,i-ranges[i]);
            maxR[l]=Math.max(maxR[l],Math.min(n,i+ranges[i]));
        }
        int i=0,farthest=0,cend=0,taps=0;
        while(cend<n)
        {
            while(i<=cend)
                farthest=Math.max(farthest,maxR[i++]);
            if(farthest==cend)
                return -1;
            cend=farthest;
            taps++;
        }
        return taps;
    }
}