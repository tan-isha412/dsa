class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n=nums.length,maxm=0;
        Arrays.sort(nums);
        int[] dp=new int[n];
        int[] prev=new int[n];
        Arrays.fill(dp,1);
        Arrays.fill(prev,-1);
        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[i]%nums[j]==0 && dp[j]+1>dp[i])
                {
                    dp[i]=dp[j]+1;
                    prev[i]=j;
                }
            }
            if(dp[i]>dp[maxm])
                maxm=i;
        }
        List<Integer> l=new ArrayList<>();
        for(int curr=maxm;curr!=-1;curr=prev[curr])
            l.add(nums[curr]);
        return l;
    }
}