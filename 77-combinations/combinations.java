class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        backtrack(1,k,n,new ArrayList<>());
        return ans;
    }
    public void backtrack(int curr,int k,int n,List<Integer> l)
    {
        if(l.size()==k)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        if(curr>n) return;
        for(int i=curr;i<=n;i++)
        {
            l.add(i);
            backtrack(i+1,k,n,l);
            l.remove(l.size()-1);
        }
    }
}