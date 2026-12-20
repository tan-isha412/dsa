class Solution {
    public int lastStoneWeightII(int[] stones) {
        int totalSum = 0;
        for (int num : stones) {
            totalSum += num;
        }
        int target = totalSum / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; 
        for (int num : stones) {
            for (int j = target; j >= num; j--) 
            {
                if (dp[j - num])
                    dp[j] = true;
            }
        }
        for (int s1 = target; s1 >= 0; s1--) 
        {
            if (dp[s1]) 
                return totalSum - 2 * s1;
        }
        return 0;
    }
}