class Solution {
    public boolean judgeSquareSum(int c) {
        if(c<=1) return true;
        int l=0,r=(int)Math.sqrt(c);
        while(l<=r)
        {
            long sq=(long)l*l+(long)r*r;
            if(sq==c)
                return true;
            else if(sq>c)
                r--;
            else
                l++;
        }
        return false;
    }
}