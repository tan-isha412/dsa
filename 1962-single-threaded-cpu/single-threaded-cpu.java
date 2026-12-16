class Solution {
    public int[] getOrder(int[][] tasks) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->
        {
            if(a[1]==b[1])
                return a[2]-b[2];
            return a[1]-b[1];
        });
        int[][] tsk=new int[tasks.length][3];
        for(int i=0;i<tasks.length;i++)
        {
            tsk[i][0]=tasks[i][0];
            tsk[i][1]=tasks[i][1];
            tsk[i][2]=i;
        }
        int[] ans=new int[tasks.length];
        Arrays.sort(tsk,(a,b)->a[0]-b[0]);
        int i=0,time=0;
        int c=0;
        while(c<tsk.length)
        {
            if(pq.isEmpty() && time<tsk[i][0])
                time=tsk[i][0];
            while(i<tsk.length && tsk[i][0]<=time)
                pq.offer(tsk[i++]);
            int[] curr=pq.poll();
            ans[c++]=curr[2];           
            time+=curr[1];
        }
        return ans;
    }
}