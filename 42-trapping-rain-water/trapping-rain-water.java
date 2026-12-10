class Solution {
    public int trap(int[] height) {
        int lmax=Integer.MIN_VALUE,rmax=Integer.MIN_VALUE;
        int l=0,r=height.length-1;
        int water=0;
        while(l<r)
        {
            if(height[l]>height[r])
            {
                if(height[r]>=rmax)
                    rmax=height[r];
                else
                    water+=rmax-height[r];
                r--;
            }
            else
            {
                if(height[l]>=lmax)
                    lmax=height[l];
                else
                    water+=lmax-height[l];
                l++;
            }
        }
        return water;
    }
}