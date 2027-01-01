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
    boolean res = false; 
    public boolean hasPathSum(TreeNode root, int targetSum) {
        pathSum(root,targetSum,0);
        return res;
    }
    public void pathSum(TreeNode root, int target, int sum){
        if(root == null){
            return;
        }
        sum += root.val;
        if(root.left == null && root.right == null){
            if(sum == target){
                res = true;
            }
            return;
        }
        pathSum(root.left,target,sum);
        pathSum(root.right,target,sum);
    }
}