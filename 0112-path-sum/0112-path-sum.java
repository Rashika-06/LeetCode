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
    public boolean hasPathSum(TreeNode root, int targetSum) {

        // If the tree is empty
        if (root == null) {
            return false;
        }

        // If it is a leaf node
        if (root.left == null && root.right == null) {
            return targetSum == root.val;
        }

        // Subtract current node value
        int remainingSum = targetSum - root.val;

        // Check left or right subtree
        return hasPathSum(root.left, remainingSum) ||
               hasPathSum(root.right, remainingSum);
    }
}