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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy=new ListNode(-101);
        dummy.next=head;
        ListNode prev=dummy;
        ListNode curr=dummy.next;
        while(curr!=null)
        {
            ListNode next=curr.next;
            int n=0;
            while(next!=null && next.val==curr.val)
            {
                next=next.next;
                n++;
            }
            if(n>0)
                prev.next=next;
            else
                prev=curr;
            curr=prev.next;
        }
        return dummy.next;
    }
}