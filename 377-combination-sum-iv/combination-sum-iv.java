class Solution {
    public int combinationSum4(int[] nums, int target) {
        Integer[] memo = new Integer[target + 1];
        return solve(nums, target, memo);
    }
    private int solve(int[] nums, int rem, Integer[] memo) {
        if (rem == 0) return 1;
        if (rem < 0) return 0;
        if (memo[rem] != null) return memo[rem];

        int count = 0;
        for (int n : nums) {
            count += solve(nums, rem - n, memo);
        }
        return memo[rem] = count;
    }
}
