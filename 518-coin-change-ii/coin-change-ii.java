class Solution {
    public int change(int amount, int[] coins) {
        long[] dp=new long[amount+1];
        dp[0]=1;
        for(int c:coins)
        {
            for(int i=c;i<=amount;i++)
            {
                if(dp[i-c]>0)
                    dp[i]+=dp[i-c];
            }
        }
        return (int)dp[amount];
    }
}