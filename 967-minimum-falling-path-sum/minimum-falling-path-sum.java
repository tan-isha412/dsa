class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[][] dp=new int[n][n];
        for(int i=1;i<n;i++)
            Arrays.fill(dp[i],Integer.MIN_VALUE);
        for(int i=0;i<n;i++)
            dp[0][i]=matrix[0][i];
        int minm=Integer.MAX_VALUE;
        for(int i=1;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                int c1=dp[i-1][j];
                int c2=Integer.MAX_VALUE,c3=Integer.MAX_VALUE;
                if(j>0)
                    c2=dp[i-1][j-1];
                if(j<n-1)
                    c3=dp[i-1][j+1];
                int mim=Math.min(c3,Math.min(c1,c2));
                dp[i][j]=Math.max(dp[i][j],mim+matrix[i][j]);
            }
        }
        for(int j=0;j<n;j++)
            minm=Math.min(minm,dp[n-1][j]);
        return minm;
    }
}