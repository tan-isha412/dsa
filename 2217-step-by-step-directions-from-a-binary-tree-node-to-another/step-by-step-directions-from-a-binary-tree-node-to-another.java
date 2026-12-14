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
    Map<TreeNode, TreeNode> pMap = new HashMap<>();
    String ans = "";
    int minmD = Integer.MAX_VALUE;

    public String getDirections(TreeNode root, int startValue, int destValue) {
        createParMap(root, null);
        TreeNode s = find(root, startValue);
        TreeNode prev = new TreeNode(-1);
        trace(s, prev, destValue, new StringBuilder());
        return ans;
    }

    public void createParMap(TreeNode curr, TreeNode par) {
        if (curr == null) return;
        pMap.put(curr, par);
        createParMap(curr.left, curr);
        createParMap(curr.right, curr);
    }

    public TreeNode find(TreeNode curr, int target) {
        if (curr == null) return null;
        if (curr.val == target) return curr;
        TreeNode l = find(curr.left, target);
        if (l != null) return l;
        return find(curr.right, target);
    }

    public void trace(TreeNode curr, TreeNode prev, int d, StringBuilder sb) {
        if (curr == null) return;
        if (curr.val == d) {
            if (minmD > sb.length()) {
                ans = sb.toString();
                minmD = sb.length();
            }
            return;
        }
        if (curr.left != prev) {
            sb.append('L');
            trace(curr.left, curr, d, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (curr.right != prev) {
            sb.append('R');
            trace(curr.right, curr, d, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (pMap.get(curr) != prev) {
            sb.append('U');
            trace(pMap.get(curr), curr, d, sb);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
