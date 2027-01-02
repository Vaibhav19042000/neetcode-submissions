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

       List<List<Integer>> temp = new ArrayList<>();
       List<Integer> ans = new ArrayList<>();
       traversal(root,0,temp);
       for(int i = 0;i<temp.size();i++){
        List<Integer> q = temp.get(i);
        if(!q.isEmpty()){
        ans.add(q.get(0));
        }
       }
       return ans;
    }
    public void traversal(TreeNode root,int index,List<List<Integer>> temp){

if(root == null) return;
if(index == temp.size()){
List<Integer> t = new ArrayList<>();
temp.add(t);
}
temp.get(index).add(root.val);
traversal(root.right,index+1,temp);
traversal(root.left,index+1,temp);
    }
}
