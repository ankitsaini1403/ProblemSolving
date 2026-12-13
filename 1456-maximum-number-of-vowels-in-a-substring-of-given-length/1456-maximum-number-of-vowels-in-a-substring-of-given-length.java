class Solution {
    public int maxVowels(String s, int k) {
        int count =0 ;
        int left =0 ;
        int right =0 ;
        int max = 0 ;
         
         while(right<s.length()){
              
              char ch = s.charAt(right);
              if("aeiou".indexOf(ch)!= -1)count++ ;
             
             if(right- left+1 == k){
                 max = Math.max(max, count);
                 right++;
                 char c = s.charAt(left);
                 if("aeiou".indexOf(c)!= -1)count--;
                 left++ ;
             }
             else {
                 right++;
             }
              
         }

         return max ;
    }
}