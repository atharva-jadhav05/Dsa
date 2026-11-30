class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        
        
        double sum = 0 ;
        for ( int i = 0 ; i < k ; i++){
            sum += nums[i];    
        }
        double max_avg = sum/k ; 

        int left = 0 ; 
        for(int right = k ; right < nums.length ; right++){
            sum += nums[right];
            sum -= nums[left];
            left++;
            double avg = sum/k;
            if(max_avg < avg){ max_avg = avg ; }
        }
        return max_avg;

    }
}







// class Solution {
//     public double findMaxAverage(int[] nums, int k) {
//         // k is my size of window 
//         int currentsum = 0 ; // the sum of all elements in the window 
//         double maxsum = 0;// stores the max sum of the sliding window  and changes if it finds a greater sum 
//         double average = 0 ; // sotres the avg 
//         for ( int i = 0 ; i < k ; i ++){

//             currentsum=currentsum + nums[i];

//         }
//         maxsum = currentsum; // we did this so that we calculated the sum of the 1 slide of window before moving then this is the max currently
//         for (int i = k ; i < nums.length ; i++){
//             currentsum = currentsum + nums[i] - nums[i-k];

//             if(maxsum<currentsum){
//                 maxsum = currentsum;
//             }
//         }
//         average = maxsum/k;
//         return average;
//     }
// }