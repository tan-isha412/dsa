class Solution {
    public int shortestPathLength(int[][] graph) {
        int n=graph.length;
        int allvisited=(1<<n) - 1;
        boolean[][] seen=new boolean[n][allvisited+1];
        ArrayDeque<int[]> q=new ArrayDeque<>();
        for(int i=0;i<graph.length;i++)
        {
            int mask=1<<i;
            q.offer(new int[]{i,mask,0});
            seen[i][mask]=true;
        }
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            if(curr[1]==allvisited) return curr[2];
            for(int nei:graph[curr[0]])
            {
                int newmask=(1<<nei)|curr[1];
                if(!seen[nei][newmask])
                {
                    q.offer(new int[]{nei,newmask,curr[2]+1});
                    seen[nei][newmask]=true;
                }
            }
        }
        return 0;
    }
}