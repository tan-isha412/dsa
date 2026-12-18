class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        backtrack(new boolean[nums.length],nums,new ArrayList<>());
        return ans;
    }
    public void backtrack(boolean[] v,int[] nums,List<Integer> l)
    {
        if(l.size()==nums.length)
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && !v[i-1] && nums[i]==nums[i-1]) continue;
            if(!v[i])
            {
                v[i]=true;
                l.add(nums[i]);
                backtrack(v,nums,l);
                l.remove(l.size()-1);
                v[i]=false;
            }
        }
    }
}