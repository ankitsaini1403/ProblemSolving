class Solution {
    public int[] searchRange(int[] nums, int target) {
        int ans[]  = new int[2];

        int first   =  firstOccurrence(nums ,  target);
        int last =  lastOccurrence(nums , target);

        ans[0] =  first ;
        ans[1] = last ;

        return  ans ;
    }


    public  int   firstOccurrence(int [] nums , int target){
            
            int left = 0 ;
            int right  = nums.length -1 ;
            int ans =-1 ;
            while(left<=right){
                   
                   int mid =  left + (right -left)/2 ;

                   if(nums[mid] == target){
                      ans = mid ;
                    right   = mid -1 ;
                   }
                   else if(nums[mid]< target) {
                           left  =  mid +1 ;
                          
                   }
                   else {
                       right = mid -1 ;
                   }
            }
  
       return   ans ;
            
    }




    
    public  int   lastOccurrence(int [] nums , int target){
            
            int left = 0 ;
            int right  = nums.length -1 ;
            int ans =-1 ;
            while(left<=right){
                   
                   int mid =  left + (right -left)/2 ;

                   if(nums[mid] == target){
                      ans = mid ;
                     left = mid+1 ;
                   }
                   else if(nums[mid]< target) {
                           left  =  mid +1 ;
                          
                   }
                   else {
                       right = mid -1 ;
                   }
            }
  
       return   ans ;
            
    }

}