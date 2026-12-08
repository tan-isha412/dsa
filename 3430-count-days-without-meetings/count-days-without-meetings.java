class Solution {
    public int countDays(int days, int[][] meetings) {
        Arrays.sort(meetings,(a,b)->
        {
            return Integer.compare(a[0],b[0]);
        });
        int start=meetings[0][0],end=meetings[0][1];
        int tdays=days;
        for(int i=1;i<meetings.length;i++)
        {
            if(meetings[i][0]<=end)
                end=Math.max(end,meetings[i][1]);
            else
            {
                tdays-=(end-start+1);
                start=meetings[i][0];
                end=meetings[i][1];
            }
        }
        tdays-=(end-start+1);
        return tdays;
    }
}