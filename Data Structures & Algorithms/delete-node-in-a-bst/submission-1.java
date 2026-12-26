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
    public TreeNode deleteNode(TreeNode root, int key) {

        if(root==null) return null;
        
        if(key<root.val){
            root.left = deleteNode(root.left, key);
        }else if(key>root.val){
            root.right = deleteNode(root.right, key);
        }else{

            if(root.left==null && root.right==null) return null;

            if(root.left==null) return root.right;
            if(root.right==null) return root.left;


            TreeNode smallRight = smallest(root.right);
            root.val = smallRight.val;
            root.right = deleteNode(root.right, smallRight.val);
        }

        return root;

    }

    private TreeNode smallest(TreeNode node){
        while(node!=null && node.left!=null) node = node.left;
        return node;
    }

    


}

/*

traverse to node,

if 1 or 0 children simply return nll or the children
if both l and r, find smallest of r tree and replace with it and delete the smallest from right tree


*/