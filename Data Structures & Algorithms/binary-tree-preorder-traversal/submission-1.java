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
    public List<Integer> preorderTraversal(TreeNode root) {


        var stack = new Stack<TreeNode>();
        TreeNode node = root;
        var out = new ArrayList<Integer>();
        if(root==null) return out;
        while(node!=null || !stack.isEmpty()){
            if(node!=null){
                out.add(node.val);
                if(node.right!=null) stack.push(node.right);
                node = node.left;
            }else{
                node = stack.pop();
            }

        } 
        return out;
        
    }
}