class Solution {
    public int deleteAndEarn(int[] nums) {
        int maxm=0;
        for(int n:nums)
        {
            if(n>maxm) maxm=n;
        }
        int[] dp=new int[maxm+1];
        for(int n:nums)
            dp[n]+=n;
        int first=dp[0],second=Math.max(dp[0],dp[1]);
        for(int i=2;i<=maxm;i++)
        {
            int ans=Math.max(first+dp[i],second);
            first=second;
            second=ans;
        }
        return second;
    }
}