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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prevG = dummy;
        ListNode curr = dummy.next;

        while (curr != null) {
            ListNode first = curr;
            ListNode nextG = curr;
            for (int i = 0; i < k; i++) {
                if (i < k - 1 && nextG.next == null) {
                    curr = null;
                    break;
                }
                nextG = nextG.next;
            }

            if (curr == null) break;
            int cnt = k;
            ListNode prev = null;
            while (cnt > 0) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
                cnt--;
            }

            prevG.next = prev;
            first.next = nextG;
            prevG = first;
            curr = nextG;
        }

        return dummy.next;
    }
}
