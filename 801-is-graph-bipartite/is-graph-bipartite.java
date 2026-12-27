class DSU
{
    int[] par;
    DSU(int n)
    {
        this.par=new int[n];
        for(int i=0;i<n;i++)
            this.par[i]=i;
    }    
    public int find(int x)
    {
        if(par[x]==x) return x;
        return par[x]=find(par[x]);
    }
    public void union(int x,int y)
    {
        int px=find(x);
        int py=find(y);
        if(px!=py)
            par[py]=px;
    }
}
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n=graph.length;
        DSU obj=new DSU(n);
        for(int i=0;i<n;i++)
        {
            for(int v:graph[i])
            {
                if(obj.find(v)==obj.find(i))
                    return false;
                obj.union(graph[i][0],v);
            }
        }
        return true;
    }
}