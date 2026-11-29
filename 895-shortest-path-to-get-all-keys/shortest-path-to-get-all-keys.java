class Solution {
    int[] r={1,-1,0,0};
    int[] c={0,0,1,-1};
    public int shortestPathAllKeys(String[] grid) {
        int n=grid.length,m=grid[0].length();
        int mask=(1<<6)-1;
        ArrayDeque<int[]> q=new ArrayDeque<>();
        boolean[][][] seen=new boolean[n][m][mask+1];
        int allKeysMask=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                char cell = grid[i].charAt(j);
                if (Character.isLowerCase(cell))
                    allKeysMask |= 1 << (cell - 'a');
                if(cell=='@')
                {
                    q.offer(new int[]{i,j,0,0});
                    seen[i][j][0]=true;
                }
            }
        }
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            for(int i=0;i<4;i++)
            {
                int newr = curr[0] + r[i];
                int newc = curr[1] + c[i];

                if (newr < 0 || newc < 0 || newr >= n || newc >= m
                        || grid[newr].charAt(newc) == '#') continue;

                int newMask = curr[2];
                char cell = grid[newr].charAt(newc);

                if (Character.isLowerCase(cell)) {
                    newMask |= 1 << (cell - 'a');
                } else if (Character.isUpperCase(cell)) {
                    int keyBit = 1 << (cell - 'A');
                    if ((newMask & keyBit) == 0) continue;
                }

                int newDistance = curr[3] + 1;

                if (newMask == allKeysMask) return newDistance;

                if (!seen[newr][newc][newMask]) {
                    seen[newr][newc][newMask] = true;
                    q.offer(new int[]{newr, newc, newMask, newDistance});
                }
            }
        }
        return -1;
    }
}