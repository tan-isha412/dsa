class Solution {
    public int findLongestChain(int[][] pairs) {
        int n=pairs.length;
        Arrays.sort(pairs,((a,b)->
        {
            if(a[1]==b[1])
                return Integer.compare(b[0],a[0]);
            return Integer.compare(a[1],b[1]);
        }));
        int len=1;
        int last=pairs[0][1];
        for(int i=1;i<n;i++)
        {
            if(last<pairs[i][0])
            {
                last=pairs[i][1];
                len++;
            }
        }
        return len;
    }
}