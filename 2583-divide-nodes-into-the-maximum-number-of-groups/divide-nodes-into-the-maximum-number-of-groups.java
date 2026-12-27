class Solution {
    public int magnificentSets(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        int[] best = new int[n + 1];

        for (int start = 1; start <= n; start++) {
            int[] grp = new int[n + 1]; // Fresh grouping for this start
            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.offer(start);
            grp[start] = 1;

            int componentId = start;
            int mx = 1;

            while (!q.isEmpty()) {
                int u = q.poll();
                componentId = Math.min(componentId, u);

                for (int v : adj.get(u)) {
                    if (grp[v] == 0) {
                        grp[v] = grp[u] + 1;
                        mx = Math.max(mx, grp[v]);
                        q.offer(v);
                    } else if (Math.abs(grp[u] - grp[v]) != 1) {
                        return -1;
                    }
                }
            }
            best[componentId] = Math.max(best[componentId], mx);
        }
        int answer = 0;
        for (int groups : best) answer += groups;
        return answer;
    }
}