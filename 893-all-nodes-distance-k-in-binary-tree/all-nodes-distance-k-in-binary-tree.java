/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    Map<TreeNode,TreeNode> pMap=new HashMap<>();        
    List<Integer> l=new ArrayList<>();
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        createParMap(root,null);
        TreeNode f=find(root,target);
        TreeNode prev=new TreeNode(505);
        addK(f,prev,k);
        return l;
    }
    public void createParMap(TreeNode curr,TreeNode par)
    {
        if(curr==null) return;
        pMap.put(curr,par);
        createParMap(curr.left,curr);
        createParMap(curr.right,curr);
    }
    public TreeNode find(TreeNode curr,TreeNode target)
    {
        if(curr==null) return null;
        if(curr.val==target.val) return curr;
        TreeNode l=find(curr.left,target);
        if(l!=null)
            return l;
        TreeNode r=find(curr.right,target);
        if(r!=null)
            return r;
        return null;
    }
    public void addK(TreeNode curr,TreeNode prev,int k)
    {
        if(curr==null) return;
        if(k==0)
        {
            l.add(curr.val);
            return;
        }
        if(curr.left!=prev)
            addK(curr.left,curr,k-1);
        if(curr.right!=prev)
            addK(curr.right,curr,k-1);
        if(pMap.get(curr)!=prev)
            addK(pMap.get(curr),curr,k-1);
    }
}