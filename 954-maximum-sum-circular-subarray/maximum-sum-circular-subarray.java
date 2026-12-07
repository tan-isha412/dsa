class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int currMax=nums[0],currMin=nums[0];
        int maxm=nums[0],minm=nums[0];
        int tot=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            currMax=Math.max(currMax+nums[i],nums[i]);
            currMin=Math.min(currMin+nums[i],nums[i]);
            maxm=Math.max(maxm,currMax);
            minm=Math.min(minm,currMin);
            tot+=nums[i];
        }
        if(maxm<0)
            return maxm;
        return Math.max(maxm,tot-minm);
    }
}