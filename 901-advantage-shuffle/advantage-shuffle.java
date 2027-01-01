class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int[][] n1 = new int[n][2];
        int[][] n2 = new int[n][2];
        for (int i = 0; i < n; i++) {
            n1[i][0] = i;
            n2[i][0] = i;
            n1[i][1] = nums1[i];
            n2[i][1] = nums2[i];
        }
        Arrays.sort(n1, (a, b) -> Integer.compare(a[1], b[1]));
        Arrays.sort(n2, (a, b) -> Integer.compare(a[1], b[1]));
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Queue<Integer> unused = new LinkedList<>();
        int ptr = 0;
        for (int i = 0; i < n; i++) 
        {
            int num = n2[i][1];
            while (ptr < n && n1[ptr][1] <= num) 
            {
                unused.offer(n1[ptr][1]);
                ptr++;
            }
            if (ptr < n) 
                ans[n2[i][0]] = n1[ptr++][1];
            if (ptr == n)
                break;
        }
        for (int i = 0; i < n; i++) 
        {
            if (ans[i] == -1) 
                ans[i] = unused.poll();
        }
        return ans;
    }
}
