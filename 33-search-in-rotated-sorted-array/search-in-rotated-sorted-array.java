class Solution {
    public int search(int[] nums, int target) {
        int l=0,r=nums.length-1;
        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(nums[l]<=nums[mid])
            {
                if(nums[l]<=target && target<=nums[mid])
                    r=mid;
                else
                    l=mid+1;
            }
            else
            {
                if(nums[mid]<=target && target<=nums[r])
                    l=mid;
                else
                    r=mid-1;
            }
        }
        if(nums[l]!=target) return -1;
        return l;
    }
}