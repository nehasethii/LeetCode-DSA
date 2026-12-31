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
    Stack<TreeNode> asc = new Stack<>();
    Stack<TreeNode> desc = new Stack<>();
    public boolean findTarget(TreeNode root, int k) {
        if(root == null){
            return false;
        }
        TreeNode temp = root;
        asc.push(temp);
        while(temp.left != null){
            asc.push(temp.left);
            temp = temp.left;
        }
        temp = root;
        desc.push(temp);
        while(temp.right != null){
            desc.push(temp.right);
            temp = temp.right;
        }
        TreeNode i = getSmallest();
        TreeNode j = getLargest();
        while(i != null && j != null && i != j && i.val <= j.val){
            int sum = i.val + j.val;
            if(sum == k){
                return true;
            }
            else if(sum < k){
                i = getSmallest();
            }
            else{
                j = getLargest();
            }
        }
        return false;
    }
    public TreeNode getSmallest(){
        if(asc.isEmpty()){
            return null;
        }
        TreeNode smallest = asc.peek();
        TreeNode temp = smallest;
        asc.pop();
        if(temp.right != null){
            asc.push(temp.right);
            temp = temp.right;
            while(temp.left != null){
                asc.push(temp.left);
                temp = temp.left;
            }
        }
        return smallest;
    }
    public TreeNode getLargest(){
        if(desc.isEmpty()){
            return null;
        }
        TreeNode largest = desc.peek();
        TreeNode temp = largest;
        desc.pop();
        if(temp.left != null){
            desc.push(temp.left);
            temp = temp.left;
            while(temp.right != null){
                desc.push(temp.right);
                temp = temp.right;
            }
        }
        return largest;
    }
}