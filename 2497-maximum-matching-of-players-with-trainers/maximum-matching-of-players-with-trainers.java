class Solution {
    public int matchPlayersAndTrainers(int[] players, int[] trainers) {
        int tt=trainers.length;
        Arrays.sort(players);
        Arrays.sort(trainers);
        int ptr=0,done=0;
        for(int p:players)
        {
            while(ptr<tt && trainers[ptr]<p)
                ptr++;
            if(ptr<tt)
            {
                done++;
                ptr++;
            }
            if(ptr==tt)
                break;
        }
        return done;
    }
}