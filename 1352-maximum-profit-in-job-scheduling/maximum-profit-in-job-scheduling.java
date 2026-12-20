class Solution {
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n=startTime.length;
        int[][] jobs=new int[n][3];
        for(int i=0;i<n;i++)
        {
            jobs[i][0]=startTime[i];
            jobs[i][1]=endTime[i];
            jobs[i][2]=profit[i];
        }
        int[] dp=new int[n];
        Arrays.sort(jobs,((a,b)->Integer.compare(a[1],b[1])));
        dp[0]=jobs[0][2];
        for(int i=1;i<n;i++)
        {
            int currProfit=jobs[i][2];
            int prevIndex=bs(jobs,i-1);
            if(prevIndex!=-1)
                currProfit+=dp[prevIndex];
            dp[i]=Math.max(dp[i-1],currProfit);
        }
        return dp[n-1];
    }
    public int bs(int[][] jobs,int end)
    {
        int targetS=jobs[end+1][0],ans=-1,start=0;
        while(start<=end)
        {
            int mid=(start+end)/2;
            if(jobs[mid][1]<=targetS)
            {
                ans=mid;
                start=mid+1;
            }
            else
                end=mid-1;
        }
        return ans;
    }
}