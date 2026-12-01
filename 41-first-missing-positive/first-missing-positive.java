class Solution {
    public int firstMissingPositive(int[] nums) {
        int minm=1;
        Set<Integer> s=new HashSet<>();
        for(int n:nums)
        {
            s.add(n);
            if(n==minm)
            {
                int x=n+1;
                while(true)
                {
                    if(!s.contains(x))
                    {
                        minm=x;
                        break;
                    }
                    else
                        x+=1;
                }
            }
        }
        return minm;
    }
}