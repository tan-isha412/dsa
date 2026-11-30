class Solution {
    int[] r={0,0,0,1,-1};
    int[] c={0,1,-1,0,0};
    public int minCost(int[][] grid) {
        int minm=Integer.MAX_VALUE;
        int m=grid.length,n=grid[0].length;
        ArrayDeque<int[]> q=new ArrayDeque<>();
        q.offer(new int[]{m-1,n-1,0});
        int[][] memo=new int[m][n];
        for(int i=0;i<m;i++)
            Arrays.fill(memo[i],Integer.MAX_VALUE);
        memo[m-1][n-1]=0;
        while(!q.isEmpty())
        {
            int s=q.size();
            for(int j=0;j<s;j++)
            {
                int[] curr=q.poll();
                if(memo[curr[0]][curr[1]]<curr[2]) continue;
                for(int i=1;i<5;i++)
                {
                    int newr=curr[0]+r[i],newc=curr[1]+c[i];
                    if(newr<0 || newc<0 || newr>=grid.length || newc>=grid[0].length) continue;
                    int nextCell = grid[newr][newc];
                    boolean isFree = (newr + r[nextCell] == curr[0]) && (newc + c[nextCell] == curr[1]);
                    int newCost = curr[2] + (isFree ? 0 : 1);
                    if (newCost < memo[newr][newc]) 
                    {
                        memo[newr][newc] = newCost;
                        if (isFree) q.offerFirst(new int[]{newr, newc, newCost});
                        else q.offerLast(new int[]{newr, newc, newCost});
                    }

                }
            }
        }
        return memo[0][0];
    }
}