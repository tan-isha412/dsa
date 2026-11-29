class Solution {
    int[] r={1,-1,0,0};
    int[] c={0,0,1,-1};
    public int orangesRotting(int[][] grid) {
        int minutes=0;
        int fresh=0;
        ArrayDeque<int[]> q=new ArrayDeque<>();
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==2)
                    q.offer(new int[]{i,j});
                if(grid[i][j]==1)
                    fresh++;
            }
        }
        if(fresh==0) return 0;
        if(fresh==grid.length*grid[0].length) return -1;
        while(!q.isEmpty())
        {
            int s=q.size();
            for(int i=0;i<s;i++)
            {
                int[] curr=q.poll();
                for(int j=0;j<4;j++)
                {
                    int newr=curr[0]+r[j],newc=curr[1]+c[j];
                    if(newr<0 || newr>=grid.length || newc<0 || newc>=grid[0].length || grid[newr][newc]!=1) continue;
                    grid[newr][newc]=2;
                    fresh--;
                    q.offer(new int[]{newr,newc});
                    if(fresh==0) return minutes+1;
                }
            }
            minutes++;
        }
        return -1;
    }
}