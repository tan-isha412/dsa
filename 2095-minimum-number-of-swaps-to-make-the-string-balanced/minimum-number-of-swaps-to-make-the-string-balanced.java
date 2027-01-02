class Solution {
    public int minSwaps(String s) {
        int c=0,maxC=0;
        for(char ch:s.toCharArray())
        {
            if(ch=='[')
                c--;
            else
            {
                c++;
                maxC=Math.max(maxC,c);
            }
        }
        return (maxC+1)/2;
    }
}