class Solution {
    int cnt=0;
    public int countArrangement(int n) {
        backtrack(new boolean[n],1,n,new ArrayList<>());
        return cnt;
    }
    public void backtrack(boolean[] v,int pos,int n,List<Integer> l)
    {
        if(l.size()==n)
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
                    l.add(i);
                    backtrack(v,pos+1,n,l);
                    l.remove(l.size()-1);
                    v[i-1]=false;
                }
            }
        }
    }
}