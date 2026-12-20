class Solution {
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int n:nums)
            sum+=n;
        if(sum%2!=0) return false;
        int targ=sum/2;
        boolean[] can=new boolean[targ+1];
        can[0]=true;
        for(int n:nums)
        {
            for(int i=targ;i>=n;i--)
            {
                if(can[i-n])
                    can[i]=true;
                if(can[targ])
                    return true;
            }
        }
        return can[targ];
    }
}