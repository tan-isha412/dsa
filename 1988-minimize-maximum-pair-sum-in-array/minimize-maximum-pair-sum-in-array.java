class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int maxm=Integer.MIN_VALUE;
        int l=0,r=nums.length-1;
        while(l<r)
        {
            maxm=Math.max(maxm,nums[r]+nums[l]);
            l++;
            r--;
        }
        return maxm;
    }
}