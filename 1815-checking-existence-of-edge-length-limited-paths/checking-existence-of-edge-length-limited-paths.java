class DSU
{
    int n;
    int[] par;
    DSU(int n)
    {
        this.n=n;
        this.par=new int[n];
        for(int i=0;i<n;i++)
            this.par[i]=i;
    }
    public int find(int x)
    {
        if(this.par[x]==x) return x;
        return par[x]=find(par[x]);
    }
    public void union(int x,int y)
    {
        int px=find(x),py=find(y);
        if(px!=py)
            par[px]=py;
    }
}
class Solution {
    public boolean[] distanceLimitedPathsExist(int n, int[][] edgeList, int[][] queries) {
        Arrays.sort(edgeList, (a, b) -> Integer.compare(a[2], b[2]));
        int[][] q=new int[queries.length][4];
        for(int i=0;i<queries.length;i++)
        {
            q[i][0]=queries[i][0];
            q[i][1]=queries[i][1];
            q[i][2]=queries[i][2];
            q[i][3]=i;
        }
        Arrays.sort(q, (a, b) -> Integer.compare(a[2], b[2]));
        DSU obj=new DSU(n);
        boolean[] ans=new boolean[queries.length];
        int edgeIndex = 0;
        for (int[] qu : q) 
        {
            while (edgeIndex < edgeList.length
                    && edgeList[edgeIndex][2] < qu[2]) 
            {
                int[] e = edgeList[edgeIndex++];
                obj.union(e[0], e[1]);
            }
            ans[qu[3]] = obj.find(qu[0]) == obj.find(qu[1]);
        }
        return ans;
    }
}