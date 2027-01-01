class Solution {
    public int maximizeGreatness(int[] nums) {
        Arrays.sort(nums); 
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int num : nums) 
            q.offer(num);
        int len = 0;
        for (int num : nums) 
        {
            while (!q.isEmpty() && q.peek() <= num) 
                q.poll();
            if (!q.isEmpty()) 
            {
                q.poll();
                len++;
            }
        }
        return len;
    }
}
