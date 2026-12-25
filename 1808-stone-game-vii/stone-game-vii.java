class Solution {
    public int stoneGameVII(int[] stones) {
        int n = stones.length;
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) 
            prefixSum[i + 1] = prefixSum[i] + stones[i];
        int[][] dp = new int[n][n];
        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                int sumLeft = prefixSum[j + 1] - prefixSum[i + 1];
                int lc = sumLeft - dp[i + 1][j];
                int sumRight = prefixSum[j] - prefixSum[i];
                int rc = sumRight - dp[i][j - 1];
                dp[i][j] = Math.max(lc, rc);
            }
        }
        return dp[0][n - 1];
    }
}
