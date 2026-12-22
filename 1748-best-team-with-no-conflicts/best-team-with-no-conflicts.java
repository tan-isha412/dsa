class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n=ages.length;
        int[][] ip=new int[n][2];
        for(int i=0;i<n;i++)
        {
            ip[i][0]=scores[i];
            ip[i][1]=ages[i];
        }
        Arrays.sort(ip,((a,b)->
        {
            if(a[1]==b[1])
                return a[0]-b[0];
            return a[1]-b[1];
        }));
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = ip[i][0];
        }
        int maxm=dp[0];
        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(ip[j][0]<=ip[i][0] && dp[j]+ip[i][0]>dp[i])
                    dp[i]=ip[i][0]+dp[j];
            }
            if(dp[i]>maxm)
                maxm=dp[i];
        }
        return maxm;
    }
}