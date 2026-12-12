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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root == null )return ans;
        Queue<TreeNode> queueForNodes = new LinkedList<>();
        queueForNodes.offer(root);
        while(!queueForNodes.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int size = queueForNodes.size();
            for(int i =0;i<size;i++){
                TreeNode tempNode = queueForNodes.poll();
                temp.add(tempNode.val);
                if(tempNode.left != null)queueForNodes.offer(tempNode.left);
                if(tempNode.right != null)queueForNodes.offer(tempNode.right);
            }
            ans.add(temp);
        }
        return ans;

        
    }
}