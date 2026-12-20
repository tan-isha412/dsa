class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum=0;
        for(int n:stones)
            sum+=n;
        int target=sum/2;
        boolean[] dp=new boolean[target+1];
        dp[0]=true;
        for(int n:stones)
        {
            for(int j=target;j>=n;j--)
            {
                if(dp[j-n])
                    dp[j]=true;
            }
        }
        for(int i=target;i>=0;i--)
        {
            if(dp[i])
                return sum-i*2;
        }
        return 0;
    }
}