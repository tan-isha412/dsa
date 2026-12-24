class Solution {
    public int minInsertions(String s) {
        int n=s.length();
        int[][] dp=new int[n][n];
        for(int i=n-2;i>=0;i--)
        {
            for(int j=i+1;j<n;j++)
            {
                if(s.charAt(i)==s.charAt(j))
                    dp[i][j]=dp[i+1][j-1];
                else
                {
                    int c1=dp[i+1][j]+1;
                    int c2=dp[i][j-1]+1;
                    if(c1<=c2)
                        dp[i][j]=c1;
                    else
                        dp[i][j]=c2;
                }
            }
        }
        return dp[0][n-1];
    }
}