class Solution {
    int cnt=0;
    public int countArrangement(int n) {
        backtrack(new boolean[n],1,n);
        return cnt;
    }
    public void backtrack(boolean[] v,int pos,int n)
    {
        if(pos>n)
        {
            cnt++;
            return;
        }
        for(int i=1;i<=n;i++)
        {
            if(!v[i-1])
            {
                if(i%pos==0 || pos%i==0)
                {
                    v[i-1]=true;
                    backtrack(v,pos+1,n);
                    v[i-1]=false;
                }
            }
        }
    }
}