class Solution {
    int MOD=1000000007;
    int[] row = {1, -1, 0, 0};
    int[] col = {0, 0, 1, -1};
    public int countPaths(int[][] grid) {
        int m=grid.length,n=grid[0].length;
        int[][] dp=new int[m][n];
        int ans=0;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
                ans=(ans+dfs(i,j,grid,dp))%MOD;
        }
        return ans;
    }
    public int dfs(int r,int c,int[][] grid,int[][] dp)
    {
        if(dp[r][c]!=0)
            return dp[r][c];
        int curr=1;
        for(int i=0;i<4;i++)
        {
            int newr=r+row[i],newc=c+col[i];
            if(newr<0 || newc<0 || newr>=grid.length || newc>=grid[0].length || grid[newr][newc]<=grid[r][c]) continue;
            curr=(curr+dfs(newr,newc,grid,dp))%MOD;
        }
        dp[r][c]=curr;
        return curr;
    }
}