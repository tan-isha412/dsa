class Solution {
    Set<Integer> cols=new HashSet<>();
    Set<Integer> diag1=new HashSet<>();         //row-col
    Set<Integer> diag2=new HashSet<>();         //row+col
    List<List<String>> ans=new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        backtrack(0,n,new ArrayList<>());
        return ans;
    }
    public void backtrack(int r,int n,List<String> l)
    {
        if(r==n)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=0;i<n;i++)
        {
            if(!cols.contains(i) && !diag1.contains(r-i) && !diag2.contains(r+i))
            {
                char[] row = new char[n];
                Arrays.fill(row, '.');
                row[i] = 'Q';
                cols.add(i);
                diag1.add(r-i);
                diag2.add(r+i);
                l.add(new String(row));
                backtrack(r+1,n,l);
                diag2.remove(r+i);
                diag1.remove(r-i);
                cols.remove(i);
                l.remove(l.size()-1);
            }
        }
    }
}