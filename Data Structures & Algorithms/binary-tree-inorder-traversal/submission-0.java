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
    public List<Integer> inorderTraversal(TreeNode root) {
        
        Stack<TreeNode> stack = new Stack<>();
        List<Integer> out = new ArrayList<>();

        fill(root, stack);

        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            out.add(node.val);

            if(node.right!=null){
                fill(node.right, stack);
            }
        }

        return out;


    }

    private void fill(TreeNode node, Stack<TreeNode> stack){
        while(node!=null){
            stack.push(node);
            node = node.left;
        }
    }
}