class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int curr=0,maxm=curr;
        for(int i=0;i<s.length();i++)
        {
            int val=0;
            char ch=s.charAt(i);
            if(chars.indexOf(ch)!=-1)
                val=vals[chars.indexOf(ch)];
            else
                val=ch-'a'+1;
            curr=Math.max(curr+val,val);
            maxm=Math.max(maxm,curr);
        }
        return maxm;
    }
}