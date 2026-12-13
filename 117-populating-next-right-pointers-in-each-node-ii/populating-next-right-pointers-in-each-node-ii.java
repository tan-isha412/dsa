/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null) return null;
        ArrayDeque<Node> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty())
        {
            int s=q.size();
            Node prev=null;
            for(int i=0;i<s;i++)
            {
                Node curr=q.poll();
                if(i==s-1)
                    curr.next=null;
                if(i!=0)
                    prev.next=curr;
                if(curr.left!=null)
                    q.offer(curr.left);
                if(curr.right!=null)
                    q.offer(curr.right);
                prev=curr;
            }
        }
        return root;
    }
}