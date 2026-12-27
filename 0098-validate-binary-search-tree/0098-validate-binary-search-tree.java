
class Solution {
    public boolean isValidBST(TreeNode root) {
        
         
         if(root == null) return true ;

         if(root.left != null   &&   max(root.left)>= root.val) return false ;

         if(root.right!= null &&    min(root.right)<= root.val) return false ;


         return     isValidBST(root.left) && isValidBST(root.right);
      

    }


    public int   max(TreeNode root){
           TreeNode curr = root ;

           while(curr.right!= null){
              curr = curr.right ;
           }

           return   curr.val ;
    }


    public int min(TreeNode root){
          TreeNode curr = root ;

          while(curr.left != null) {
               curr   =   curr.left ;
          }

          return   curr.val ;
    }
}