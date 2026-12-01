class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r && nums[l] <= nums[l + 1]) {
            l++;
        }
        if (l == r) return 0;
        while (r > 0 && nums[r] >= nums[r - 1]) {
            r--;
        }
        int minm = Integer.MAX_VALUE, maxm = Integer.MIN_VALUE;
        for (int i = l; i <= r; i++) {
            minm = Math.min(minm, nums[i]);
            maxm = Math.max(maxm, nums[i]);
        }
        while (l > 0 && nums[l - 1] > minm) {
            l--;
        }
        while (r < nums.length - 1 && nums[r + 1] < maxm) {
            r++;
        }
        return r - l + 1;
    }
}
