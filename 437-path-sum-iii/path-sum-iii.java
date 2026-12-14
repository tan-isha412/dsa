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
    int suMm=0;
    public int pathSum(TreeNode root, int targetSum) {
        if(root==null) return 0;
        return sum(root,0L,targetSum)+pathSum(root.left,targetSum)+pathSum(root.right,targetSum);
    }
    public int sum(TreeNode root,long currSum,int targetSum)
    {
        if(root==null) return 0;
        currSum+=root.val;
        int cnt=0;
        if(currSum==targetSum)
            cnt++;
        cnt+=sum(root.left,currSum,targetSum);
        cnt+=sum(root.right,currSum,targetSum);    
        return cnt;    
    }
}