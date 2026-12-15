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
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode dum=new ListNode(-10001);
        ListNode curr=dum;
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->(a.val-b.val));
        for (ListNode node : lists) 
        {
            if(node != null)
                pq.offer(node); 
        }
        while(!pq.isEmpty())
        {
            ListNode pop=pq.poll();
            curr.next=pop;
            curr=curr.next;
            if(pop.next!=null)
                pq.offer(pop.next);
        }
        return dum.next;
    }
}