class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> m=new HashMap<>();
        m.put(0,1);
        int psum=0,ans=0;
        for(int n:nums)
        {
            psum+=n;
            ans+=m.getOrDefault(psum-k,0);
            m.put(psum,m.getOrDefault(psum,0)+1);
        }
        return ans;
    }
}