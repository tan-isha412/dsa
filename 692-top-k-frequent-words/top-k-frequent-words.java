class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        Map<String,Integer> m=new HashMap<>();
        for(String w:words)
            m.put(w,m.getOrDefault(w,0)+1);
        PriorityQueue<String> pq=new PriorityQueue<>((a,b)->
        {
            if(m.get(a).equals(m.get(b)))
                return b.compareTo(a);
            return m.get(a)-m.get(b);
        });
        for(String w:m.keySet())
        {
            pq.offer(w);
            if(pq.size()>k)
                pq.poll();
        }
        List<String> list = new ArrayList<>();
        while (!pq.isEmpty()) {
            list.add(pq.poll());
        }
        Collections.reverse(list);
        return list;
    }
}