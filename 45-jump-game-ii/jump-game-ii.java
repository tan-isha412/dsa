class Solution {
    public int jump(int[] nums) {
        if(nums.length==1) return 0;
        int currend=0,farthest=0;
        int jumps=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i>currend) return 0;
            currend=Math.max(currend,i+nums[i]);
            if(i==farthest)
            {
                farthest=currend;
                jumps++;
            }
            if(farthest>=nums.length-1)
                break;
        }
        return jumps;
    }
}