class MedianFinder {
    PriorityQueue<Integer> p1;
    PriorityQueue<Integer> p2;
    public MedianFinder() {
        p1=new PriorityQueue<>();
        p2=new PriorityQueue<>((a,b)->b-a);
    }
    
    public void addNum(int num) {
        p1.offer(num);
        if(p1.size()>p2.size())
        {
            p2.offer(p1.poll());
            if(p1.size()<p2.size())
                p1.offer(p2.poll());
        }
    }
    
    public double findMedian() {
        if(p1.size()>p2.size())
            return p1.peek();
        double n1=p1.peek();
        double n2=p2.peek();
        return (n1+n2)/2;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */