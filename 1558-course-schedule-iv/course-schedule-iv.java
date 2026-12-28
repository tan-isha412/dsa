class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++)
            adj.add(new ArrayList<>());
        for(int[] p:prerequisites)
            adj.get(p[0]).add(p[1]);
        List<Boolean> ans=new ArrayList<>();
        for(int[] q:queries)
            ans.add(topo(q[0],q[1],adj,new HashSet<>()));
        return ans;
    }
    public boolean topo(int curr,int goal,ArrayList<ArrayList<Integer>> adj,Set<Integer> v)
    {
        if(curr==goal) return true;
        v.add(curr);
        for(int nei:adj.get(curr))
        {
            boolean ans=topo(nei,goal,adj,v);
            if(ans) return true;
        }
        return false;
    }
}