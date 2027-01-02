
class Solution {
     
     List<Integer>ans     =new  ArrayList<>();
    
    public boolean findTarget(TreeNode root, int k) {
        
        inorder(root);
         
         int left = 0;
         int right = ans.size()-1 ;

         while(left < right){
            int sum = ans.get(left) + ans.get(right);
             if(sum == k) return true ;
             else if(sum<k) left++ ;
             else right-- ;
         }

         return false ;
    }

    public  void inorder(TreeNode root){
          
          if(root == null) return  ;

           inorder(root.left);
           ans.add(root.val);
           inorder(root.right);


    }
}