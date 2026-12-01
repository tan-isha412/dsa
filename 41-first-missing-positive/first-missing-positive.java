class Solution {
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            while(nums[i]>0 && nums[i]<=n && nums[nums[i]-1]!=nums[i])
            {
                int temp=nums[i];
                int temp2=nums[temp-1];
                nums[temp-1]=temp;
                nums[i]=temp2;
            }
        }
        for(int i=1;i<=n;i++)
        {
            if(nums[i-1]!=i)
                return i;
        }
        return n+1;
    }
}