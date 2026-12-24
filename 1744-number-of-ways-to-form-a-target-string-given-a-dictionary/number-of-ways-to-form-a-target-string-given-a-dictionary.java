class Solution {
    public int numWays(String[] words, String target) {
        int MOD=1000000007;
        int cols=words[0].length();
        int n=target.length();
        if(n>cols) return 0;
        int[][] f=new int[cols][26];
        for(String w:words)
        {
            for(int i=0;i<cols;i++)
                f[i][w.charAt(i)-'a']++;
        }
        int[][] dp=new int[cols+1][n+1];
        dp[0][0]=1;
        for(int i=1;i<=cols;i++)
        {
            dp[i][0]=1;
            for(int j=1;j<=n;j++)
            {
                int skip=dp[i-1][j];
                int take = (int) (((long) dp[i - 1][j - 1] * f[i - 1][target.charAt(j - 1) - 'a']) % MOD);
                dp[i][j]=(skip+take)%MOD;
            }
        }
        return dp[cols][n];
    }
}