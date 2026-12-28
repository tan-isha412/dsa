class Solution {
    char[] ch={'A','C','G','T'};
    public int minMutation(String startGene, String endGene, String[] bank) {
        int n=endGene.length();
        Set<String> bk=new HashSet<>();
        for(String b:bank)
            bk.add(b);
        ArrayDeque<String> q=new ArrayDeque<>();
        q.offer(startGene);
        int cnt=0;
        while(!q.isEmpty())
        {
            int s=q.size();
            for(int k=0;k<s;k++)
            {
                String curr=q.poll();
                if(curr.equals(endGene)) return cnt;
                for(int i=0;i<n;i++)
                {
                    for(int j=0;j<4;j++)
                    {
                        if(curr.charAt(i)!=ch[j])
                        {
                            String c=curr.substring(0,i)+String.valueOf(ch[j])+curr.substring(i+1);
                            if(!bk.contains(c)) continue;
                            q.offer(c);
                            bk.remove(c);
                        }
                    }
                }
            }
            cnt++;
        }
        return -1;
    }
}