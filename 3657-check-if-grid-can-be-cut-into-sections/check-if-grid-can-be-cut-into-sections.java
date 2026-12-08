class Solution {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        Arrays.sort(rectangles,(a,b)->
        {
            if(a[0]==b[0])
                return Integer.compare(a[2],b[2]);
            return Integer.compare(a[0],b[0]);
        });
        int end=rectangles[0][2];
        int cnt=0;
        for(int i=1;i<rectangles.length;i++)
        {
            if(rectangles[i][0]<end)
                end=Math.max(end,rectangles[i][2]);
            else
            {
                cnt++;
                end=rectangles[i][2];
            }
        }
        if(cnt>=2) return true;
        cnt=0;
        Arrays.sort(rectangles,(a,b)->
        {
            if(a[1]==b[1])
                return Integer.compare(a[3],b[3]);
            return Integer.compare(a[1],b[1]);
        });
        end=rectangles[0][3];
        for(int i=1;i<rectangles.length;i++)
        {
            if(rectangles[i][1]<end)
                end=Math.max(end,rectangles[i][3]);
            else
            {
                cnt++;
                end=rectangles[i][3];
            }
        }
        if(cnt>=2) return true;
        return false;
    }
}