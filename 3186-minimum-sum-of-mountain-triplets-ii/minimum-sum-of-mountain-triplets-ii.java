class Solution {
    public int minimumSum(int[] nums) {
        int n=nums.length;
        int[] lminm=new int[n];
        int[] rminm=new int[n];
        int minm=Integer.MAX_VALUE;
        lminm[0]=Integer.MAX_VALUE;
        rminm[n-1]=Integer.MAX_VALUE;
        for(int i=1;i<n;i++)
            lminm[i]=Math.min(lminm[i-1],nums[i-1]);
        for(int i=n-2;i>=0;i--)
            rminm[i]=Math.min(rminm[i+1],nums[i+1]);
        for(int i=1;i<n-1;i++)
        {
            if(lminm[i]<nums[i] && nums[i]>rminm[i])
                minm=Math.min(minm,lminm[i]+rminm[i]+nums[i]);
        }
        return minm==Integer.MAX_VALUE?-1:minm;
    }
}