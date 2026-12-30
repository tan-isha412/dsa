class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n=flips.length;
        int maxSeen=1,cnt=0;
        for(int i=1;i<=n;i++)
        {
            maxSeen=Math.max(maxSeen,flips[i-1]);
            if(i==maxSeen)
                cnt++;
        }
        return cnt;
    }
}