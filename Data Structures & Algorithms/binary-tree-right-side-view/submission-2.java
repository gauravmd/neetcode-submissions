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
    public List<Integer> rightSideView(TreeNode root) {




        List<Integer> out = new ArrayList<>();

        if(root==null) return out;

        recurse(root, 0, out);
        
        return out;
        
    }

    private void recurse(TreeNode node, int level, List<Integer> list){
        if(node==null) return ;

        if(level==list.size()) list.add(node.val);

        if(node.right!=null) recurse(node.right, level+1, list);
        if(node.left!=null) recurse(node.left, level+1, list);
    }
}
