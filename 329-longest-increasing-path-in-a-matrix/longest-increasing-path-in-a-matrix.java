class Solution {
    int[] row = {1, -1, 0, 0};
    int[] col = {0, 0, 1, -1};
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        int[][] dp = new int[m][n]; 
        int maxm = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                maxm = Math.max(maxm, dfs(i, j, matrix, dp));
            }
        }
        return maxm;
    }

    public int dfs(int r, int c, int[][] matrix, int[][] dp) {
        if (dp[r][c] != 0) {
            return dp[r][c];
        }
        int currentMax = 1; 
        for (int i = 0; i < 4; i++) {
            int newr = r + row[i];
            int newc = c + col[i];
            if (newr < 0 || newc < 0 || newr >= matrix.length || newc >= matrix[0].length 
                || matrix[newr][newc] <= matrix[r][c]) {
                continue;
            }
            currentMax = Math.max(currentMax, 1 + dfs(newr, newc, matrix, dp));
        }
        dp[r][c] = currentMax;
        return currentMax;
    }
}
