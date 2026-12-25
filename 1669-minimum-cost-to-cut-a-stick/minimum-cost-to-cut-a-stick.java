class Solution {
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);
        int m = cuts.length;
        int[][] dp = new int[m][m];
        for (int[] row : dp) 
            Arrays.fill(row, -1);
        return cut(cuts, 0, m - 1, 0, n, dp);
    }
    public int cut(int[] cuts, int l, int r, int le, int re, int[][] dp) {
        if (l > r) return 0;
        if (dp[l][r] != -1) return dp[l][r];
        int ans = Integer.MAX_VALUE;
        for (int i = l; i <= r; i++) 
        {
            int curr = cuts[i];
            int lans = cut(cuts, l, i - 1, le, curr, dp);
            int rans = cut(cuts, i + 1, r, curr, re, dp);
            ans = Math.min(ans, lans + rans + (re - le));
        }
        return dp[l][r] = ans;
    }
}
