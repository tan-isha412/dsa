class Solution {
    public int[] finalPrices(int[] prices) {
        ArrayDeque<Integer> st=new ArrayDeque<>();
        int[] disc=new int[prices.length];
        for(int i=0;i<prices.length;i++)
        {
            while(!st.isEmpty() && prices[i]<=prices[st.peek()])
            {
                int idx=st.pop();
                disc[idx]=-prices[i];
            }
            st.push(i);
        }
        for(int i=0;i<prices.length;i++)
            disc[i]+=prices[i];
        return disc;
    }
}