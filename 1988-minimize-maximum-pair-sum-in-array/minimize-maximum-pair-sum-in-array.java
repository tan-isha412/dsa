class Solution {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        long maxm=Long.MIN_VALUE;
        int l=0,r=nums.length-1;
        while(l<r)
        {
            maxm=Math.max(maxm,(long)nums[r]+(long)nums[l]);
            l++;
            r--;
        }
        return (int)maxm;
    }
}