class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] order=new int[numCourses];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++)
            adj.add(new ArrayList<>());
        int[] indegree=new int[numCourses];
        for(int[] p:prerequisites)
        {
            adj.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }
        ArrayDeque<Integer> q=new ArrayDeque<>();
        int idx=0;
        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
                q.offer(i);
        }
        while(!q.isEmpty())
        {
            int curr=q.poll();
            order[idx++]=curr;
            for(int nei:adj.get(curr))
            {
                indegree[nei]--;
                if(indegree[nei]==0)
                    q.offer(nei);
            }
        }
        return idx==numCourses?order:new int[0];
    }
}