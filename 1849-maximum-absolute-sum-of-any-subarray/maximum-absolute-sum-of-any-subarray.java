class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxCurr = nums[0], maxSoFar = nums[0];
        int minCurr = nums[0], minSoFar = nums[0];
        for (int i = 1; i < nums.length; i++) {
            maxCurr = Math.max(nums[i], maxCurr + nums[i]);
            maxSoFar = Math.max(maxSoFar, maxCurr);
            minCurr = Math.min(nums[i], minCurr + nums[i]);
            minSoFar = Math.min(minSoFar, minCurr);
        }
        return Math.max(maxSoFar, Math.abs(minSoFar));
    }
}
