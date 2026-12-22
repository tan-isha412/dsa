class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n=nums.length;
        int[] lis=new int[n];
        int[] lds=new int[n];
        Arrays.fill(lis,1);
        Arrays.fill(lds,1);
        for(int i=1;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                if(nums[i]>nums[j] && lis[i]<lis[j]+1)
                    lis[i]=lis[j]+1;
            }
        }
        for(int i=n-2;i>0;i--)
        {
            for(int j=i+1;j<n;j++)
            {
                if(nums[i]>nums[j] && lds[i]<lds[j]+1)
                    lds[i]=lds[j]+1;
            }
        }
        int maxm=0;
        for(int i=0;i<n;i++)
        {
            if(lis[i]>1 && lds[i]>1)
                maxm=Math.max(maxm,lis[i]-1+lds[i]);
        }
        return n-maxm;
    }
}