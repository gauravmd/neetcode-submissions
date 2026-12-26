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

        LinkedList<TreeNode> list = new LinkedList<>();
        list.offer(root);
        while(!list.isEmpty()){
            out.add(list.get(0).val);
            LinkedList<TreeNode> next = new LinkedList<>();
            for(TreeNode node: list){
                if(node.right!=null) next.add(node.right);
                if(node.left!=null) next.add(node.left);
            }
            list = next;
        }

        return out;
        
    }
}
