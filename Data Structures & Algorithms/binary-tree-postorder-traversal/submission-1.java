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
    public List<Integer> postorderTraversal(TreeNode root) {



        var seen = new Stack<Boolean>();
        var stack = new Stack<TreeNode>();

        var out = new ArrayList<Integer>();

        if(root==null) return out;
        stack.push(root);
        seen.push(false);

        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            if(seen.peek()){
                seen.pop();
                out.add(node.val);
            }else{
                seen.pop();
                stack.push(node);
                seen.push(true);
                if(node.right!=null){
                    stack.push(node.right);
                    seen.push(false);
                }
                if(node.left!=null){
                    stack.push(node.left);
                    seen.push(false);
                }
            }
        }
        return out;
        
    }
}