class Solution {
    public int jump(int[] nums) {
        if(nums.length==1) return 0;
        int currend=0,farthest=0;
        int jumps=0;
        for(int i=0;i<nums.length;i++)
        {
            currend=Math.max(currend,i+nums[i]);
            if(currend>=nums.length-1)
                return jumps+1;
            if(i==farthest)
            {
                farthest=currend;
                jumps++;
            }
        }
        return jumps;
    }
}