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
class Pair {
    TreeNode node;
    int col;
    Pair(TreeNode node, int col) {
        this.node = node;
        this.col = col;
    }
}

class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        int minCol = 0, maxCol = 0;
        Queue<Pair> q = new ArrayDeque<>();
        q.offer(new Pair(root, 0));
        while (!q.isEmpty()) {
            int size = q.size();
            Map<Integer, List<Integer>> levelMap = new HashMap<>();
            for (int i = 0; i < size; i++) 
            {
                Pair curr = q.poll();
                minCol = Math.min(minCol, curr.col);
                maxCol = Math.max(maxCol, curr.col);
                levelMap.putIfAbsent(curr.col, new ArrayList<>());
                levelMap.get(curr.col).add(curr.node.val);
                if (curr.node.left != null)
                    q.offer(new Pair(curr.node.left, curr.col - 1));
                if (curr.node.right != null)
                    q.offer(new Pair(curr.node.right, curr.col + 1));
            }
            for (int col : levelMap.keySet()) 
            {
                List<Integer> samePosNodes = levelMap.get(col);
                Collections.sort(samePosNodes);
                map.putIfAbsent(col, new ArrayList<>());
                map.get(col).addAll(samePosNodes);
            }
        }
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = minCol; i <= maxCol; i++) 
            ans.add(map.get(i));
        return ans;
    }
}
