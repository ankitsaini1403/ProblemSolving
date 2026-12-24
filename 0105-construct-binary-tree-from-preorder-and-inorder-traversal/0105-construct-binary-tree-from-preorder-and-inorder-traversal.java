
class Solution {
    HashMap<Integer , Integer>map = new HashMap<>();
    int preorderIndex =0 ;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
          
          for(int i = 0 ; i<inorder.length ; i++){
                 map.put(inorder[i], i);
          }

          return  build(preorder , 0 , preorder.length-1);
    }


    public TreeNode build(int[] preorder , int left , int right){
          if(left>right) return null ;

          TreeNode root = new TreeNode(preorder[preorderIndex++]);

           int inorderIndex =  map.get(root.val);

           root.left = build(preorder, left ,  inorderIndex-1);
          root.right =  build(preorder , inorderIndex+1 , right);

          return root ;
    }
}