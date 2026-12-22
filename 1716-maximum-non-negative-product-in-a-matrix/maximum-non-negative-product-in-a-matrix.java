class Solution {
    final int MOD = 1000000007;
    public int maxProductPath(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        long[][] maxDp = new long[m][n];
        long[][] minDp = new long[m][n];
        maxDp[0][0] = minDp[0][0] = grid[0][0];
        for (int i = 1; i < m; i++) 
            maxDp[i][0] = minDp[i][0] = maxDp[i - 1][0] * grid[i][0];
        for (int j = 1; j < n; j++) 
            maxDp[0][j] = minDp[0][j] = maxDp[0][j - 1] * grid[0][j];
        for (int i = 1; i < m; i++) 
        {
            for (int j = 1; j < n; j++) 
            {
                long val = grid[i][j];
                long c1 = maxDp[i - 1][j] * val;
                long c2 = minDp[i - 1][j] * val;
                long c3 = maxDp[i][j - 1] * val;
                long c4 = minDp[i][j - 1] * val;
                maxDp[i][j] = Math.max(Math.max(c1, c2), Math.max(c3, c4));
                minDp[i][j] = Math.min(Math.min(c1, c2), Math.min(c3, c4));
            }
        }
        if (maxDp[m - 1][n - 1] < 0) return -1;
        return (int) (maxDp[m - 1][n - 1] % MOD);
    }
}
