class Solution {
    public int maxFrequency(int[] nums, int k) {
        int l=0;
        long sum=0;
        int maxL=1;
        Arrays.sort(nums);
        for(int r=0;r<nums.length;r++)
        {
            sum+=nums[r];
            while(((long)nums[r] * (long)(r-l+1)-sum)>k)
                sum-=nums[l++];
            maxL=Math.max(maxL,r-l+1);
        }
        return maxL;
    }
}