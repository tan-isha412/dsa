class Solution {
    public int integerBreak(int n) {
        int[] dp=new int[n+1];
        dp[2]=1;
        for(int i=3;i<=n;i++)
        {
            for(int j=1;j<i;j++)
            {
                int cMax=j*(i-j);
                if((dp[j]*(i-j))>cMax)
                    cMax=(dp[j]*(i-j));
                if(dp[i]<cMax)
                    dp[i]=cMax;
            }
        }
        return dp[n];
    }
}