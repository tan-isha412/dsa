class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        sum(0,target,candidates,new ArrayList<>());
        return ans;
    }
    public void sum(int start,int target,int[] candidates,List<Integer> l)
    {
        if(target<0 || start==candidates.length) return;
        if(target==0)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        l.add(candidates[start]);
        sum(start,target-candidates[start],candidates,l);
        l.remove(l.size()-1);
        sum(start+1,target,candidates,l);
    }
}