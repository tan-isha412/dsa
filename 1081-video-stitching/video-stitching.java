class Solution {
    public int videoStitching(int[][] clips, int time) {
        int n = clips.length;
        Arrays.sort(clips, (a, b) -> {
            if (a[0] == b[0]) return Integer.compare(a[1], b[1]);
            return Integer.compare(a[0], b[0]); 
        });
        int i = 0;
        int start = 0, diff = 0, jumps = 0;
        while (i <= n) {
            if (i < n && clips[i][0] <= start) 
            {
                if (diff < (clips[i][1] - start)) 
                    diff = clips[i][1] - start;
                i++; 
            } 
            else 
            {
                if (diff == 0) return -1;  
                start += diff;
                diff = 0;
                jumps++;
                if (start >= time) break; 
                if (i == n) break;
            }
        }
        return start >= time ? jumps : -1;
    }
}
