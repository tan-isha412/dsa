class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n=times.length;
        int[][] tms=new int[n][3];
        for(int i=0;i<n;i++)
        {
            tms[i][0]=times[i][0];
            tms[i][1]=times[i][1];
            tms[i][2]=i;
        }
        Arrays.sort(tms,(a,b)->a[0]-b[0]);
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->a[0]-b[0]);
        PriorityQueue<Integer> avail=new PriorityQueue<>();
        int nextChair=0;
        for(int[] t:tms)
        {
            while(!pq.isEmpty() && t[0]>=pq.peek()[0])
                avail.offer(pq.poll()[1]);
            int ch=avail.isEmpty()?nextChair++:avail.poll();
            if(t[2]==targetFriend)
                return ch;
            pq.offer(new int[]{t[1],ch});
        }
        return -1;
    }
}