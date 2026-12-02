class Solution {
    public long maximumTripletValue(int[] nums) {
        int n=nums.length;
        int[] lmax=new int[n];
        int[] rmax=new int[n];
        lmax[0]=-1;
        rmax[n-1]=-1;
        for(int i=1;i<n;i++)
            lmax[i]=Math.max(lmax[i-1],nums[i-1]);
        for(int i=n-2;i>=0;i--)
            rmax[i]=Math.max(rmax[i+1],nums[i+1]);
        long maxm=0;
        for(int i=1;i<n-1;i++)
        {
            long v = (long)(lmax[i] - nums[i]) * rmax[i];
            if(v>maxm)
                maxm=v;
        }
        return maxm;
    }
}