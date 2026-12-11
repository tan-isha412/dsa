/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int len1=0,len2=0;
        ListNode cA=headA;
        ListNode cB=headB;
        while(cA!=null)
        {
            cA=cA.next;
            len1++;
        }
        while(cB!=null)
        {
            cB=cB.next;
            len2++;
        }
        int diff=(len1>len2)?len1-len2:len2-len1;
        ListNode[] start=trav(headA,len1,headB,len2);
        while(start[0]!=start[1])
        {
            start[0]=start[0].next;
            start[1]=start[1].next;
        }
        return start[0];
    }
    public ListNode[] trav(ListNode a,int l1,ListNode b,int l2)
    {
        if(l2>l1)
            return trav(b,l2,a,l1);
        int diff=l1-l2;
        while(diff>0)
        {
            a=a.next;
            diff--;
        }
        return new ListNode[]{a,b};
    }
}