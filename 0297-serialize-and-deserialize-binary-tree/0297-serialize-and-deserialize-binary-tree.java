
public class Codec {

   
    public String serialize(TreeNode root) {

        if(root ==null) {
             return "#";
        }
        return    root.val +"," + serialize(root.left) +"," +serialize(root.right) ;
        
    }
  int i ; 
    public TreeNode deserialize(String data) {
         String ans[] = data.split(",");
           i =0 ;
         return build(ans);     
    }


    public TreeNode build(String[] ans){
            String value = ans[i++];
            if(value.equals("#")){
                  return null ;
            }

            TreeNode root =    new TreeNode(Integer.parseInt(value));

            root.left  = build(ans);
            root.right  = build(ans);
            return root ;
    }
}
