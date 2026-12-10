class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Integer> st=new ArrayDeque<>();
        int n=temperatures.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && temperatures[i]>temperatures[st.peek()])
            {
                int idx=st.pop();
                ans[idx]=i-idx;
            }
            st.push(i);
        }
        return ans;
    }
}