class Solution {
    public String removeKdigits(String num, int k) {
        ArrayDeque<Character> st=new ArrayDeque<>();
        int i=0;
        while(i<num.length())
        {
            while(!st.isEmpty() && k>0 && st.peek()>num.charAt(i))
            {
                st.pop();
                k--;
            }
            st.push(num.charAt(i++));
        }
        while (k > 0 && !st.isEmpty()) 
        {
            st.pop();
            k--;
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty())
            sb.append(st.pop());
        sb.reverse();
        i=0;
        int s=sb.length();
        while(i<s && sb.charAt(i)=='0')
            i++;
        sb.delete(0,i);
        return i==s?"0":sb.toString();
    }
}