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
        List<Integer> temp = new ArrayList<>();
        pathSum(root,targetSum,0,temp);
        return ans;
    }
    public void pathSum(TreeNode root, int target, int sum, List<Integer> temp){
        if(root == null){
            return;
        }
        sum += root.val;
        temp.add(root.val);
        if(root.left == null && root.right == null){
            if(sum == target){
                List<Integer> t = new ArrayList<>(temp);
                ans.add(t);
            }
            temp.remove(temp.size() - 1);
            return;
        }
        pathSum(root.left,target,sum,temp);
        pathSum(root.right,target,sum,temp);
        temp.remove(temp.size() - 1);
    }
}