class Solution {
    int[] row={-1,1,0,0};
    int[] col={0,0,-1,1};
    public int getMaximumGold(int[][] grid) {
        int maxm=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
                maxm=Math.max(maxm,collect(i,j,grid,0));
        }
        return maxm;
    }
    public int collect(int r,int c,int[][] grid,int sum)
    {
        if(r<0 || c<0 || r==grid.length || c==grid[0].length || grid[r][c]==0)
            return sum;
        sum+=grid[r][c];
        int val=grid[r][c];
        grid[r][c]=0;
        int maxm=0;
        for(int i=0;i<4;i++)
        {
            int newr=r+row[i],newc=c+col[i];
            int ans=collect(newr,newc,grid,sum);
            if(ans>maxm)
                maxm=ans;
        }
        grid[r][c]=val;
        return maxm;
    }
}