class Solution {
    public int sumOfBeauties(int[] nums) {
        int n=nums.length;
        int[] lmax=new int[n];
        int[] rmin=new int[n];
        lmax[0]=Integer.MIN_VALUE;
        rmin[n-1]=Integer.MAX_VALUE;
        for(int i=1;i<n;i++)
            lmax[i]=Math.max(lmax[i-1],nums[i-1]);
        for(int i=n-2;i>=0;i--)
            rmin[i]=Math.min(rmin[i+1],nums[i+1]);
        int sum=0;
        for(int i=1;i<n-1;i++)
        {
            if(lmax[i]<nums[i] && nums[i]<rmin[i])
                sum+=2;
            else if(nums[i-1]<nums[i] && nums[i]<nums[i+1])
                sum++;
        }
        return sum;
    }
}