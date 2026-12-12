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
    List<List<Integer>> ans = new ArrayList<>();

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        trav(root, targetSum, new ArrayList<>());
        return ans;
    }
    public void trav(TreeNode root, int rSum, List<Integer> l) {
        if (root == null) return;
        l.add(root.val);
        rSum -= root.val;
        if (rSum == 0 && root.left == null && root.right == null) {
            ans.add(new ArrayList<>(l));
        } else {
            trav(root.left, rSum, l);
            trav(root.right, rSum, l);
        }
        l.remove(l.size() - 1);
    }
}
