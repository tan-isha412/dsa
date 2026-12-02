class Solution {
    public int partitionDisjoint(int[] nums) {
        int p=0,maxm=nums[0],leftMax=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            maxm=Math.max(maxm,nums[i]);
            if(nums[i]<leftMax)
            {
                p=i;
                leftMax=maxm;
            }
        }
        return p+1;
    }
}