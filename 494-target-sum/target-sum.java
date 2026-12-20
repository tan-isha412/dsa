class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        for(int n:nums)
            sum+=n;
        if (Math.abs(target) > sum || (sum - target) % 2 != 0) return 0;
        int goal = (sum - target) / 2;
        int[] ways = new int[goal + 1];
        ways[0] = 1;  
        for (int x : nums) 
        {
            for (int s = goal; s >= x; s--) 
                ways[s] += ways[s - x];
        }
        return ways[goal];
    }
}