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
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        // print(preorder, "pre");
        // print(inorder, "in");

       
        int n = preorder.length;
        if(n == 0) {
            return null;
        }
        if(n==1){
            return new TreeNode(preorder[0]);
        }
        TreeNode root = new TreeNode(preorder[0]);

        int rootPos = search(root.val, inorder);
       // System.out.println(rootPos);

        int leftTreeLen = rootPos;
        int rightTreeLen = n-1 - rootPos;

        if(leftTreeLen>0) {
            root.left = buildTree(Arrays.copyOfRange(preorder, 1, rootPos+1), Arrays.copyOfRange(inorder, 0, rootPos));
        }
        if(rightTreeLen>0) {
            root.right = buildTree(Arrays.copyOfRange(preorder, rootPos+1, n), Arrays.copyOfRange(inorder, rootPos+1, n));
        }

        return root;
    }

    private int search(int val, int arr[]){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==val) return i;
        }
        return -1;
    
    }

    private void print(int arr[], String name){
        for(int i=0; i<arr.length; i++) name += " " + arr[i];
        System.out.println(name);
    }


    
}
