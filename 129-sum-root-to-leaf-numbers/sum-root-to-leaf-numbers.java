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
    int sum=0;
    public int sumNumbers(TreeNode root) {
        sumN(root,0);
        return sum;
    }
    public void sumN(TreeNode root,int currSum)
    {
        if(root==null) return;
        currSum=currSum*10+root.val;
        if(root.left==null && root.right==null)
        {
            sum+=currSum;
            return;
        }
        sumN(root.left,currSum);
        sumN(root.right,currSum);
    }
}