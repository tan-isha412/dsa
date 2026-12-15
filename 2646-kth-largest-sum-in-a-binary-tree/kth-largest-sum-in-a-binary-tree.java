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
class Solution {
    public long kthLargestLevelSum(TreeNode root, int k) {
        ArrayDeque<TreeNode> q=new ArrayDeque<>();
        PriorityQueue<Long> pq=new PriorityQueue<>();
        q.offer(root);
        while(!q.isEmpty())
        {
            int s=q.size();
            long sum=0;
            for(int i=0;i<s;i++)
            {
                TreeNode curr=q.poll();
                sum+=curr.val;
                if(curr.left!=null) 
                    q.offer(curr.left);
                if(curr.right!=null)
                    q.offer(curr.right);
            }
            pq.offer(sum);
            if(pq.size()>k)
                pq.poll();
        }
        if(pq.size()!=k) return -1;
        return pq.peek();
    }
}