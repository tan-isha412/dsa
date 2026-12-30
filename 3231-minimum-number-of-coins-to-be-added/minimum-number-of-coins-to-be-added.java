class Solution {
    public int minimumAddedCoins(int[] coins, int target) {
        int n=coins.length;
        Arrays.sort(coins);
        int maxR=0,cns=0;
        int i=0;
        while(maxR<target)
        {
            if(i<n && coins[i]<=maxR+1)
                maxR+=coins[i++];
            else
            {
                cns++;
                maxR=2*maxR+1;
            }
        }
        return cns;
    }
}