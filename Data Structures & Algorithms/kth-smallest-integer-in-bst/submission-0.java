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

    int index = 0;
    int k = 0;
    TreeNode kNode = null;

    public int kthSmallest(TreeNode root, int k) {
        
        this.k = k;
        dfs(root);

        return kNode.val;

    }


    private void dfs(TreeNode node){
        if(node==null || kNode!=null) return ;
        if(node.left!=null) dfs(node.left);

        if(kNode!=null) return;

        index++;
        if(index==k) {
            kNode = node;
            return;
        }

        if(node.right!=null) dfs(node.right);
    }
}
