class Solution {
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) 
    {
        Map<Integer, Integer> m = new HashMap<>();
        m.put(0, 1);
        int cnt = 0;
        long ans = 0; 
        for (int n : nums) 
        {
            if (n % modulo == k) 
                cnt++;
            int target = (cnt - k + modulo) % modulo;
            ans += m.getOrDefault(target, 0);
            int rem = cnt % modulo;
            m.put(rem, m.getOrDefault(rem, 0) + 1);
        }
        return ans;
    }
}
