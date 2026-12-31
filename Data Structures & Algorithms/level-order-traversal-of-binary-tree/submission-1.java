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
    //private HashMap<Integer,List<Integer>> mp = new HashMap<>();
    //private int index;
    public List<List<Integer>> levelOrder(TreeNode root) {
       // int length = lengthOfNode(root);
        List<List<Integer>> ans = new ArrayList<>();
       
       /* for(int i= 0; i< mp.size();i++){
            List t = mp.get(i);
            ans.add(t);
        }*/
        dfs(root,0,ans);
        return ans;
    }
    private void dfs(TreeNode root,int index,List<List<Integer>> ans){
        if(root == null) return;
        if(index == ans.size()){
            ans.add(new ArrayList<Integer>());
        }
        ans.get(index).add(root.val);
        dfs(root.left,index+1,ans);
        dfs(root.right,index+1,ans);
    }
/*
    private int lengthOfNode(TreeNode root){
if(root == null) return 0;
index = index+1;
int left = lengthOfNode(root.left);
int right = lengthOfNode(root.right);
index = index -1;
if(mp.containsKey(index)){
    List<Integer> q = mp.get(index);
    q.add(root.val);
    mp.put(index,q);
}else{
    List<Integer> temp = new ArrayList<>();
    temp.add(root.val);
    mp.put(index,temp);
}
return 1+Math.max(left,right);
    }
    */
    
}
