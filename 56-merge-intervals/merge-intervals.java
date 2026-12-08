class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> {
            return Integer.compare(a[0], b[0]);
        });
        ArrayList<int[]> l=new ArrayList<>();
        int start=intervals[0][0],end=intervals[0][1];
        for(int i=1;i<intervals.length;i++)
        {
            if(intervals[i][0]<=end)
                end=Math.max(end,intervals[i][1]);
            else
            {
                l.add(new int[]{start,end});
                start=intervals[i][0];
                end=intervals[i][1];
            }
        }
        l.add(new int[]{start,end});
        int[][] ans=new int[l.size()][2];
        for(int i=0;i<l.size();i++)
        {
            ans[i][0]=l.get(i)[0];
            ans[i][1]=l.get(i)[1];
        }
        return ans;
    }
}