class Solution {
    public int numTilePossibilities(String tiles) {
        int[] f=new int[26];
        for(char ch:tiles.toCharArray())
            f[ch-'A']++;
        return backtrack(f);
    }
    public int backtrack(int[] f)
    {
        int sum=0;
        for(int i=0;i<26;i++)
        {
            if(f[i]==0) continue;
            sum++;
            f[i]--;
            sum+=backtrack(f);
            f[i]++;
        }
        return sum;
    }
}