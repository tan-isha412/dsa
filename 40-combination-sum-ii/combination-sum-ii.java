class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        sum(0,target,candidates,new ArrayList<>());
        return ans;
    }
    public void sum(int start,int targ,int[] c,List<Integer> l)
    {
        if(targ==0)
        {
            ans.add(new ArrayList<>(l));
            return ;
        }
        if(targ<0 || start==c.length) return;
        for(int i=start;i<c.length;i++)
        {
            if(i>start && c[i]==c[i-1]) continue;
            l.add(c[i]);
            sum(i+1,targ-c[i],c,l);
            l.remove(l.size()-1);
        }
    }
}