class Solution {
    int[] v={1,0};
    public int longestOnes(int[] nums, int k) {
        int l=0;
        int sum=0,maxL=0;
        for(int r=0;r<nums.length;r++)
        {
            sum+=v[nums[r]];
            while(sum>k)
                sum-=v[nums[l++]];
            if(r-l+1>maxL)
                maxL=r-l+1;
        }
        return maxL;
    }
}