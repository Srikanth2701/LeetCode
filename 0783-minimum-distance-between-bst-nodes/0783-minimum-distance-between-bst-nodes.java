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
    public int minDiffInBST(TreeNode root) {
        List<Integer> vals = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode n = q.poll();
            if(n != null){
                vals.add(n.val);
                q.offer(n.left);
                q.offer(n.right);
            }
        }
        Collections.sort(vals);
        int min = Integer.MAX_VALUE;
        for(int i=1; i < vals.size(); i++){
            min = Math.min(min,vals.get(i)-vals.get(i-1));
        }
        return min;
    }
}