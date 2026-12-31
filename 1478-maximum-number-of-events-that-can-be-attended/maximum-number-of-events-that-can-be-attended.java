class Solution {
    public int maxEvents(int[][] events) {
        int n=events.length;
        Arrays.sort(events,((a,b)->
        {
            return Integer.compare(a[0],b[0]);
        }));
        PriorityQueue<Integer> minHeap=new PriorityQueue<>();
        int attended = 0; 
        int i = 0, day = 0;
        while (i < n || !minHeap.isEmpty()) 
        {
            if (minHeap.isEmpty()) 
                day = events[i][0];
            while (i < n && events[i][0] <= day) 
            {
                minHeap.offer(events[i][1]); 
                i++;
            }
            minHeap.poll();
            attended++;
            day++; 
            while (!minHeap.isEmpty() && minHeap.peek() < day) 
                minHeap.poll();
        }
        return attended;
    }
}