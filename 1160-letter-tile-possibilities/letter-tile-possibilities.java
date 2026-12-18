class Solution {
    int cnt=0;
    public int numTilePossibilities(String tiles) {
        char[] chars=tiles.toCharArray();
        Arrays.sort(chars);
        String s=new String(chars);
        backtrack(new boolean[s.length()],s,"");
        return cnt;
    }
    public void backtrack(boolean[] done,String s,String curr)
    {
        if(!curr.equals(""))
            cnt++;
        for(int i=0;i<s.length();i++)
        {
            if(i>0 && !done[i-1] && s.charAt(i)==s.charAt(i-1))
                continue;
            if(!done[i])
            {
                done[i]=true;
                backtrack(done,s,curr+String.valueOf(s.charAt(i)));
                done[i]=false;
            }
        }
    }
}