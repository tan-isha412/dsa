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
    int diff=0;
    public int maxAncestorDiff(TreeNode root) {
        maxDiff(root,10001,-1);
        return diff;
    }
    public void maxDiff(TreeNode root,int minm,int maxm)
    {
        if(root==null) return;
        minm=Math.min(minm,root.val);
        maxm=Math.max(maxm,root.val);
        if(diff<maxm-minm)
            diff=maxm-minm;
        maxDiff(root.left,minm,maxm);
        maxDiff(root.right,minm,maxm);
    }
}