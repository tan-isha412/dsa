class StockSpanner {
    List<Integer> p;
    public StockSpanner() {
        this.p=new ArrayList<>();
    }
    public int next(int price) {
        int curr=p.size()-1;
        while(curr>=0 && price>=p.get(curr))
            curr--;
        this.p.add(price);
        return p.size()-curr-1;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */