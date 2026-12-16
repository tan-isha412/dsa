class Pair
{
    String uname;
    int score;
    Pair(String s,int sc)
    {
        this.uname=s;
        this.score=sc;
    }
}
class SORTracker {
    PriorityQueue<Pair> pq;
    PriorityQueue<Pair> pq2;
    public SORTracker() {
        pq2=new PriorityQueue<>((a,b)->
        {
            if(a.score==(b.score))
                return b.uname.compareTo(a.uname);
            return a.score-b.score;
        });
        pq=new PriorityQueue<>((a,b)->
        {
            if(a.score==(b.score))
                return a.uname.compareTo(b.uname);
            return b.score-a.score;
        });
    }
    
    public void add(String name, int score) {
        Pair obj=new Pair(name,score);
        pq2.offer(obj);
        pq.offer(pq2.poll());
    }
    
    public String get() {
        Pair obj=pq.poll();
        pq2.offer(obj);
        return pq2.peek().uname;
    }
}

/**
 * Your SORTracker object will be instantiated and called as such:
 * SORTracker obj = new SORTracker();
 * obj.add(name,score);
 * String param_2 = obj.get();
 */