class Solution {
    public int partitionDisjoint(int[] nums) {
        int leftMax = nums[0];
        int overallMax = nums[0];
        int partitionIdx = 0;

        for (int i = 1; i < nums.length; i++) {
            overallMax = Math.max(overallMax, nums[i]);
            if (nums[i] < leftMax) {
                partitionIdx = i;
                leftMax = overallMax;
            }
        }

        return partitionIdx + 1;
    }
}
