class Solution {
    public int countSubarrays(int[] nums, int k) {
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < k)
                arr[i] = -1;
            else if (nums[i] > k)
                arr[i] = 1;
            else
                arr[i] = 0;
        }
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1); 
        int sum = 0, ans = 0;
        boolean found = false;
        for (int r = 0; r < nums.length; r++) {
            sum += arr[r];
            if (nums[r] == k)
                found = true;
            if (found) {
                ans += freq.getOrDefault(sum, 0);
                ans += freq.getOrDefault(sum - 1, 0);
            } else {
                freq.put(sum, freq.getOrDefault(sum, 0) + 1);
            }
        }

        return ans;
    }
}