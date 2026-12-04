class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int maxScore=0,initScore=0;
        Arrays.sort(tokens);
        int l=0,r=tokens.length-1;
        while(l<=r)
        {
            if(power>=tokens[l])
            {
                initScore++;
                power-=tokens[l++];
                maxScore=Math.max(maxScore,initScore);
            }
            else if(initScore>0)
            {
                power+=tokens[r--];
                initScore--;
            }
            else 
                break;
        }
        return maxScore;
    }
}