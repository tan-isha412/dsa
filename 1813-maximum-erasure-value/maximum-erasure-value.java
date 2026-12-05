class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int l=0;
        int maxms=0;
        int sum=0;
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
            if(sum>maxms)
                maxms=sum;
        }
        return maxms;
    }
}