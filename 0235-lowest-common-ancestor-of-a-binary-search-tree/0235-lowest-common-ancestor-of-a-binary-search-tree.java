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
    TreeNode ans = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        LCA(root,p,q);
        return ans;
    }
    public void LCA(TreeNode root, TreeNode p, TreeNode q){
        if(root == null){
            return;
        }
        if(root.val == p.val && root.val == q.val){
            ans = root;
            return;
        }
        if(root.val > p.val && root.val > q.val){
            LCA(root.left,p,q);
        }
        else if(root.val < p.val && root.val < q.val){
            LCA(root.right,p,q);
        }
        else{
            ans = root;
            return;
        }
    }
}