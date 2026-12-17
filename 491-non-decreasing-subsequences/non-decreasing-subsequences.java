class Solution {
    List<List<Integer>> ans=new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        find(0,-101,nums,new ArrayList<>());
        return ans;
    }
    public void find(int curr, int prevEle, int[] n, List<Integer> l) {
        if (l.size() >= 2) {
            ans.add(new ArrayList<>(l));
        }
        Set<Integer> used = new HashSet<>(); 
        for (int i = curr; i < n.length; i++) {
            if (n[i] < prevEle || used.contains(n[i])) 
                continue;
            used.add(n[i]);
            l.add(n[i]);
            find(i + 1, n[i], n, l); 
            l.remove(l.size() - 1);
        }
    }

}