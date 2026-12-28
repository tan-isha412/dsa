class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        int target = n * n;
        ArrayDeque<int[]> q = new ArrayDeque<>();
        boolean[] visited = new boolean[target + 1];
        
        q.offer(find(1, n)); 
        visited[1] = true;
        int cnt = 0;

        while (!q.isEmpty()) {
            int s = q.size();
            for (int i = 0; i < s; i++) {
                int[] curr = q.poll();
                if (curr[2] == target) return cnt; 
                for (int j = 1; j <= 6; j++) {
                    int nextSquare = curr[2] + j;
                    if (nextSquare <= target) {
                        int[] pos = find(nextSquare, n);
                        if (board[pos[0]][pos[1]] != -1) {
                            int dest = board[pos[0]][pos[1]];
                            pos = find(dest, n);
                        }
                        if (!visited[pos[2]]) {
                            visited[pos[2]] = true;
                            q.offer(pos);
                        }
                    }
                }
            }
            cnt++;
        }
        return -1;
    }

    public int[] find(int curr, int n) {
        int[] ans = new int[3];
        int rFromBottom = (curr - 1) / n;
        ans[0] = (n - 1) - rFromBottom;
        
        if (rFromBottom % 2 == 0) {
            ans[1] = (curr - 1) % n;
        } else {
            ans[1] = (n - 1) - ((curr - 1) % n);
        }
        ans[2] = curr;
        return ans;
    }

}