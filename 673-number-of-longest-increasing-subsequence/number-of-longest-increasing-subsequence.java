class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        int[] coun=new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(coun,1);
        int maxm=1;
        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[i]>nums[j])
                {
                    if(dp[j]+1>dp[i])
                    {
                        dp[i]=dp[j]+1;
                        coun[i]=coun[j];
                    }
                    else if(dp[j]+1==dp[i])
                        coun[i]+=coun[j];
                }
            }
            maxm=Math.max(maxm,dp[i]);
        }
        int cnt=0;
        for(int i=0;i<n;i++)
        {
            if(dp[i]==maxm)
                cnt+=coun[i];
        }
        return cnt;
    }
}