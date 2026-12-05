class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int l=0;
        long maxms=0;
        long sum=0;
        Set<Integer> s=new HashSet<>();
        for(int r=0;r<nums.length;r++)
        {
            while(l<r && s.contains(nums[r]))
            {
                s.remove(nums[l]);
                sum-=nums[l++];
            }
            s.add(nums[r]);
            sum+=nums[r];
            while(l<r && s.size()>k)
            {
                s.remove(nums[l]);
                sum-=nums[l++];
            }
            if(s.size()==k)
                maxms=Math.max(maxms,sum);
        }
        return maxms;
    }
}