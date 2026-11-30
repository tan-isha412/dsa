class Solution {
    int MOD=1000000007;
    public int countRestrictedPaths(int n, int[][] edges) {
        int[] dist=new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[n-1]=0;
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int[] e:edges)
        {
            adj.get(e[0]-1).add(new int[]{e[1]-1,e[2]});
            adj.get(e[1]-1).add(new int[]{e[0]-1,e[2]});
        }
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.offer(new int[]{n-1,0});
        while(!pq.isEmpty())
        {
            int[] curr=pq.poll();
            if (curr[1] > dist[curr[0]]) continue;
            for(int[] nei:adj.get(curr[0]))
            {
                if(dist[nei[0]]>curr[1]+nei[1])
                {
                    dist[nei[0]]=curr[1]+nei[1];
                    pq.offer(new int[]{nei[0],dist[nei[0]]});
                }
            }
        }
        int[] memo=new int[n];  
        Arrays.fill(memo,-1);        
        return dfs(dist,adj,Integer.MAX_VALUE,0,n-1,memo);
        
    }
    public int dfs(int[] dist,ArrayList<ArrayList<int[]>> adj,int prevwt,int curr,int goal,int[] memo)
    {
        if(prevwt<=dist[curr]) return 0;
        if(curr==goal) 
            return 1;
        if(memo[curr]!=-1) return memo[curr];
        long ways=0;
        for(int[] nei:adj.get(curr))
            ways=(ways+dfs(dist,adj,dist[curr],nei[0],goal,memo))%MOD;
        return memo[curr]=(int)ways;
    }
}