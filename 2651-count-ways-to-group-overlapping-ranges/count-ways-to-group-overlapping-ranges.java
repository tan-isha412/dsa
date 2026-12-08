class Solution {
    final int MOD=1000000007;
    public int countWays(int[][] ranges) {
        Arrays.sort(ranges,(a,b)->
        {
            return Integer.compare(a[0],b[0]);
        });
        int end=ranges[0][1];
        int ans=2;
        for(int i=1;i<ranges.length;i++)
        {
            if(ranges[i][0]<=end)
                end=Math.max(end,ranges[i][1]);
            else
            {
                ans=(ans*2)%MOD;
                end=ranges[i][1];
            }
        }
        return ans;
    }
}