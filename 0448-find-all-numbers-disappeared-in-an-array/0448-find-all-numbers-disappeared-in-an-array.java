class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        
        List<Integer>ans  = new ArrayList<>();


        for(int i = 0 ; i<nums.length ; i++){
               
               int value  = Math.abs(nums[i]);
               int position = value -1 ;

               if(nums[position]>0){
                  nums[position] = - nums[position];
               }
        }


          for(int i =0 ; i<nums.length ; i++){
              if(nums[i]>0) {
                 ans.add(i+1);
              }
          }


          return  ans ;
    }
}