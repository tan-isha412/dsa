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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy=new ListNode(-1);
        dummy.next=head;
        ListNode curr=dummy;
        for(int i=1;i<left;i++)
            curr=curr.next;
        ListNode prev=null;
        ListNode next=null;
        ListNode currT=curr.next;
        ListNode tail=currT;
        int n=right-left;
        while(n>=0)
        {
            next=currT.next;
            currT.next=prev;
            prev=currT;
            currT=next;
            n--;
        }
        curr.next=prev;
        tail.next=currT;
        return dummy.next;
    }
}