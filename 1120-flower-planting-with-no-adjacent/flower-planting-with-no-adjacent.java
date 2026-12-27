class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++) adj.add(new ArrayList<>());
        for(int[] p:paths)
        {
            int u=p[0],v=p[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        int[] ans=new int[n];
        for(int i=1;i<=n;i++)
        {
            Set<Integer> used=new HashSet<>();
            for(int nei:adj.get(i))
                used.add(ans[nei-1]);
            for(int j=1;j<=4;j++)
            {
                if(!used.contains(j))
                {
                    ans[i-1]=j;
                    break;
                }
            }
        }
        return ans;
    }
}