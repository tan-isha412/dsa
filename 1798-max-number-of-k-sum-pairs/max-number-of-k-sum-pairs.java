class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int l=0,r=nums.length-1;
        int cnt=0;
        while(l<r)
        {
            if(nums[l]+nums[r]>k)
                r--;
            else if(nums[l]+nums[r]<k)
                l++;
            else
            {
                l++;
                r--;
                cnt++;
            }
        }
        return cnt;
    }
}