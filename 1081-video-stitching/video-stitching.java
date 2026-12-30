class Solution {
    public int videoStitching(int[][] clips, int time) {
        if (time == 0) return 0;
        Arrays.sort(clips, (a, b) -> Integer.compare(a[0], b[0]));
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;
        int i = 0;
        int n = clips.length;
        while (currentEnd < time) {
            while (i < n && clips[i][0] <= currentEnd) {
                farthest = Math.max(farthest, clips[i][1]);
                i++;
            }
            if (farthest == currentEnd) 
                return -1;
            currentEnd = farthest;
            jumps++;
        }
        return jumps;
    }
}
