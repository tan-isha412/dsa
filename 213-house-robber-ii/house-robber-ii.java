class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        return Math.max(robH(nums,0,n-2),robH(nums,1,n-1));
    }
    public int robH(int[] nums,int s,int e) {
        if(e==s) return nums[s];
        int first=nums[s],second=Math.max(nums[s],nums[s+1]);
        for(int i=s+2;i<=e;i++)
        {
            int ans=Math.max(second,first+nums[i]);
            first=second;
            second=ans;
        }
        return second;
    }
}