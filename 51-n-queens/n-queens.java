class Solution {
    List<List<String>> ans=new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] b=new char[n][n];
        for(int i=0;i<n;i++)
            Arrays.fill(b[i],'.');
        backtrack(0,n,b);
        return ans;
    }
    public void backtrack(int r,int n,char[][] b)
    {
        if(r==n)
        {
            buildB(b);
            return;
        }
        for(int i=0;i<n;i++)
        {
            if(isSafe(r,i,b))
            {
                b[r][i]='Q';
                backtrack(r+1,n,b);
                b[r][i]='.';
            }
        }
    }
    public boolean isSafe(int r,int c,char[][] b)
    {
        int n=b.length;
        for(int i=0;i<n;i++)
        {
            if(b[i][c]=='Q') return false;
        }
        for(int i=r-1,j=c-1;i>=0 && j>=0;i--,j--)
        {
            if(b[i][j]=='Q') return false;
        }
        for(int i=r-1,j=c+1;i>=0 && j<n;i--,j++)
        {
            if(b[i][j]=='Q') return false;
        }
        return true;
    }
    public void buildB(char[][] b)
    {
        List<String> l=new ArrayList<>();
        for(int i=0;i<b.length;i++)
            l.add(new String(b[i]));
        ans.add(new ArrayList<>(l));
    }
}