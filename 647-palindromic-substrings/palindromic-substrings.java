class Solution {
    public int countSubstrings(String s) {
        int n=s.length();
        boolean[][] dp=new boolean[n][n];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
                dp[i][j]=true;
        }
        int cnt=n;
        for(int i=n-2;i>=0;i--)
        {
            for(int j=i+1;j<n;j++)
            {
                if(s.charAt(i)==s.charAt(j))
                {
                    dp[i][j]=dp[i+1][j-1];
                    if(dp[i][j]) cnt++;
                }
                else
                    dp[i][j]=false;
            }
        }
        return cnt;
    }
}