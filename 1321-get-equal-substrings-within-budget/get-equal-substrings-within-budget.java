class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int l=0,maxm=0,sum=0;
        for(int r=0;r<s.length();r++)
        {
            int val=Math.abs(s.charAt(r)-t.charAt(r));
            sum+=val;
            while(sum>maxCost)
                sum-=Math.abs(s.charAt(l)-t.charAt(l++));
            maxm=Math.max(maxm,r-l+1);
        }
        return maxm;
    }
}