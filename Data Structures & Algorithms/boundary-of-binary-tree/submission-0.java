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

    private boolean isLeaf(TreeNode node) {
        return node.left==null && node.right==null;
    }

    public List<Integer> boundaryOfBinaryTree(TreeNode root) {

        List<Integer> out = new ArrayList<>();
        if(root==null) return out;
        out.add(root.val);

        if(isLeaf(root)) return out;

        List<Integer> left = new ArrayList<>();
        Stack<Integer> right = new Stack<>();
        List<Integer> leaf = new ArrayList<>();

        findLeaf(root, leaf);
        findLeft(root.left, left);
        findRight(root.right, right);

        
        out.addAll(left);
        out.addAll(leaf);
        while(!right.isEmpty()) out.add(right.pop());

        return out;


        
    }

    private void findRight(TreeNode node, Stack<Integer> right){
        if(node==null) return;
        if(node.left==null && node.right==null) return;
        right.push(node.val);
        if(node.right!=null) findRight(node.right, right);
        else if(node.left!=null) findRight(node.left, right);
    }

    private void findLeft(TreeNode node, List<Integer> left){
        if(node==null) return;
        if(node.left==null && node.right==null) return;
        left.add(node.val);
        if(node.left!=null) findLeft(node.left, left);
        else if(node.right!=null) findLeft(node.right, left);
    }

    private void findLeaf(TreeNode node, List<Integer> leaf){
        if(node.left==null && node.right==null)  leaf.add(node.val);
        if(node.left!=null) findLeaf(node.left, leaf);
        if(node.right!=null) findLeaf(node.right, leaf);
    }




}
