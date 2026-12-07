class Solution {
    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        return Math.max(getMaxScore(nums1, nums2), getMaxScore(nums2, nums1));
    }
    private int getMaxScore(int[] base, int[] other) {
        int baseSum = 0;
        int currentGain = 0;
        int maxGain = 0;
        for (int i = 0; i < base.length; i++) {
            baseSum += base[i];
            int diff = other[i] - base[i];
            currentGain = Math.max(0, currentGain + diff);
            maxGain = Math.max(maxGain, currentGain);
        }
        return baseSum + maxGain;
    }
}
