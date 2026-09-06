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
    public int kthSmallest(TreeNode root, int k) {
        
        
    	List<Integer> traversalList = new ArrayList<Integer>();
    	
    	TreeNode cur = root;
    	
    	while(cur!=null) {
    		
    		//if for a root node left is null then print the node and move to right
    		if(cur.left==null) {
    			traversalList.add(cur.val);

    			cur=cur.right;
    		}else {
    			//if node has left nodes then
    			TreeNode prev = cur.left;
    			
    			while(prev.right!=null && prev.right!=cur) {
    				prev=prev.right;
    			}
    			
    			if(prev.right==null) {
    				prev.right=cur;
    				cur=cur.left;
    			}else {
    				prev.right=null;
    				traversalList.add(cur.val);

    				cur=cur.right;
    			}
    		}
    		
    	}
    	
    	return traversalList.get(k-1);
    	
    
    }
}
