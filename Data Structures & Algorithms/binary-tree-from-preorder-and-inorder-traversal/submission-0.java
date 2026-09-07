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
        
    	if(preorder==null || inorder==null || preorder.length!=inorder.length) {
    		return null;
    	}
    	
    	Map<Integer, Integer> hashMapIn = new HashMap<Integer, Integer>();
    	
    	for(int i=0;i<inorder.length;i++) {
    		hashMapIn.put(inorder[i], i);
    	}
    	
    	TreeNode root = buildTreePreIn(preorder,0,preorder.length-1,inorder,0,inorder.length-1,hashMapIn);
    	
    	return root;
    }
    
    private TreeNode buildTreePreIn(int[] preOrder, int ps, int pe, int[] inOrder, int is, int ie, Map<Integer,Integer> hashMapIn) {
    	
    	if(ps>pe || is>ie) {
    		return null;
    	}
    	
    	TreeNode root = new TreeNode(preOrder[ps]);
    	
    	int inRoot = hashMapIn.get(root.val);
    	
    	int numsLeft = inRoot-is;
    	
    	root.left = buildTreePreIn(preOrder,ps+1,ps+numsLeft,inOrder,is,inRoot-1,hashMapIn);
    	
    	root.right = buildTreePreIn(preOrder,ps+numsLeft+1,pe,inOrder,inRoot+1,ie,hashMapIn);
    	
    	return root;
    	
    }

}
