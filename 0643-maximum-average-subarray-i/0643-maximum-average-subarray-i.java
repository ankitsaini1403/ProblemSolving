class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int left =0 ;
        int right =0 ;
        double max  = Integer.MIN_VALUE ;
        double sum = 0;  
          
        while(right<nums.length){
            sum += nums[right];

            if(right - left +1 == k){
                  max  = Math.max(max, sum/k);
                   right++ ;
                   sum-=nums[left];
                   left++;
            }
            else {
                   right++ ;
            }
        }

        return max ;
        
    }
}