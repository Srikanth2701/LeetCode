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
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if(root1 == null) return root2;
        if(root2 == null) return root1;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root1);
        q.offer(root2);

        while(!q.isEmpty()){
            TreeNode n1 = q.poll(), n2 = q.poll();
            n1.val += n2.val;

            if(n1.left != null && n2.left != null){
                q.offer(n1.left);
                q.offer(n2.left);
            }else if(n1.left == null){
                n1.left = n2.left;
            }
            if(n1.right != null && n2.right != null){
                q.offer(n1.right);
                q.offer(n2.right);
            }else if(n1.right == null){
                n1.right = n2.right;
            }
        }
        return root1;        
    }
}