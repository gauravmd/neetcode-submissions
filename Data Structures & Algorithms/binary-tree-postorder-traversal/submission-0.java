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
        
        Stack<TreeNode> stack = new Stack<>();
        Stack<Boolean> childAddedStack = new Stack<>();
        List<Integer> list = new ArrayList<>();
        if(root==null) return list;

        stack.push(root);
        childAddedStack.push(false);
        while(!stack.isEmpty()){
            TreeNode node = stack.pop();
            boolean childAdded = childAddedStack.pop();
            if(childAdded){
                list.add(node.val);
            }else{
                stack.push(node);
                childAddedStack.push(true);
                if(node.right!=null) {
                    stack.push(node.right);
                    childAddedStack.push(false);
                }
                if(node.left!=null) {
                    stack.push(node.left);
                    childAddedStack.push(false);
                }
            }
        }
        return list;

    }
}