class Solution {
    public int getMaximumConsecutive(int[] coins) {
        Arrays.sort(coins);
        int maxReach=0;
        for(int c:coins)
        {
            if(c>maxReach+1)
                break;
            maxReach+=c;
        }
        return maxReach+1;
    }
}