class Solution {
    public int mostBooked(int n, int[][] meetings) {
        int[][] fr = new int[n][2];
        for (int i = 0; i < n; i++) 
            fr[i][1] = i;
        
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> avail = new PriorityQueue<>();
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> 
            a[0] != b[0] ? Long.compare(a[0], b[0]) : Long.compare(a[1], b[1])
        );
        
        int rum = 0;
        for (int[] m : meetings) {
            while (!pq.isEmpty() && m[0] >= pq.peek()[0]) 
                avail.offer((int) pq.poll()[1]);
            if (avail.isEmpty() && rum == n) {
                long[] curr = pq.poll();
                long dur = m[1] - m[0];
                pq.offer(new long[]{curr[0] + dur, curr[1]});
                fr[(int) curr[1]][0]++;
            } else {
                int room = avail.isEmpty() ? rum++ : avail.poll();
                pq.offer(new long[]{m[1], room});
                fr[room][0]++;
            }
        }
        
        Arrays.sort(fr, (a, b) -> a[0] != b[0] ? b[0] - a[0] : a[1] - b[1]);
        return fr[0][1];
    }
}
