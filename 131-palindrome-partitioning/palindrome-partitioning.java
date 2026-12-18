class Solution {
    List<List<String>> ans=new ArrayList<>();
    public List<List<String>> partition(String s) {
        backtrack(0,s,new ArrayList<>());
        return ans;
    }
    public void backtrack(int start,String s,List<String> l)
    {
        if(start==s.length())
        {
            ans.add(new ArrayList<>(l));
            return;
        }
        for(int i=start+1;i<=s.length();i++)
        {
            String adds=s.substring(start,i);
            if(palin(adds))
            {
                l.add(adds);
                backtrack(i,s,l);
                l.remove(l.size()-1);
            }
        }
    }
    public boolean palin(String s)
    {
        int l=0,r=s.length()-1;
        while(l<=r)
        {
            if(s.charAt(l)!=s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }
}