/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Pair
{
    TreeNode n;
    long pos;
    Pair(TreeNode n,long pos)
    {
        this.n=n;
        this.pos=pos;
    }
}
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        ArrayDeque<Pair> q=new ArrayDeque<>();
        q.offer(new Pair(root,0));
        long ans=0;
        while(!q.isEmpty())
        {
            long start = q.peek().pos;
            int s=q.size();
            long minm=Long.MAX_VALUE,maxm=-1;
            for(int i=0;i<s;i++)
            {
                Pair obj=q.poll();
                long curId = obj.pos - start;
                minm = Math.min(minm, curId);
                maxm = Math.max(maxm, curId);
                if (obj.n.left != null)
                    q.offer(new Pair(obj.n.left, 2 * curId));
                if (obj.n.right != null)
                    q.offer(new Pair(obj.n.right, 2 * curId + 1));
            }
            ans=Math.max(ans,maxm-minm+1);
        }
        return (int)ans;
    }
}