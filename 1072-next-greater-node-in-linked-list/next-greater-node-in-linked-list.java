/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Pair
{
    private int idx;
    private int p;
    Pair(int idx,int p)
    {
        this.idx=idx;
        this.p=p;
    }
    public int getP()
    {
        return this.p;
    }
    public int getIdx()
    {
        return this.idx;
    }
}
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ArrayDeque<Pair> st=new ArrayDeque<>();
        List<Integer> l=new ArrayList<>();
        int ij=0;
        while(head!=null)
        {
            while(!st.isEmpty() && head.val>st.peek().getP())
                l.set(st.pop().getIdx(),head.val);
            st.push(new Pair(ij++,head.val));
            l.add(0);
            head=head.next;
        }
        int[] ans=new int[l.size()];
        for(int i=0;i<l.size();i++)
            ans[i]=l.get(i);
        return ans;
    }
}