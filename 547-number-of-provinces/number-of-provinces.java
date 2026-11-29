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
        if(par[x]==x) return x;
        return par[x]=find(par[x]);
    }
    public void union(int x,int y)
    {
        int px=find(x),py=find(y);
        if(px!=py)
        {
            this.par[px]=this.par[py];
            this.n-=1;
        }
    }
}
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        DSU obj=new DSU(n);
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(isConnected[i][j]==1)
                    obj.union(i,j);
            }
        }
        return obj.n;
    }
}