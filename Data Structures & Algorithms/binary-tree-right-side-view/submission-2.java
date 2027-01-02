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


       List<Integer> ans = new ArrayList<>();
       traversal(root,0,ans);
       return ans;
    }
    public void traversal(TreeNode root,int index,List<Integer> temp){

if(root == null) return;
if(index == temp.size()){
temp.add(root.val);
}

traversal(root.right,index+1,temp);
traversal(root.left,index+1,temp);
    }
}
