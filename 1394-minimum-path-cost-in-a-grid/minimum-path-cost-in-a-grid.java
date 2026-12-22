class Solution {
    public int minPathCost(int[][] grid, int[][] moveCost) {
        int m=grid.length,n=grid[0].length;
        int[][] dp=new int[m][n];
        for(int i=1;i<m;i++)
            Arrays.fill(dp[i],Integer.MAX_VALUE);
        for(int i=0;i<n;i++)
            dp[0][i]=grid[0][i];
        for(int i=1;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                for(int k=0;k<n;k++)
                {
                    int c = dp[i-1][k] + moveCost[grid[i-1][k]][j] + grid[i][j];
                    if(c<dp[i][j])
                        dp[i][j]=c;
                }
            }
        }
        int minm=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            if(dp[m-1][i]<minm)
                minm=dp[m-1][i];
        }
        return minm;
    }
}