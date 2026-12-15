class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        // The slowest speed we can try is 1 banana per hour
        int min_speed = 1 ;
        
        // We will find the biggest pile to know the maximum possible speed
        int max_speed = 0;
        
        // Loop through all piles to find the biggest one
        for(int p : piles){
            // If current pile is bigger than max_speed, update max_speed
            max_speed = Math.max(max_speed,p);
        }

        // Store the best (smallest) working speed here.
        // Start with max_speed because eating the biggest pile in 1 hour always finishes in time.
        int ans = max_speed;

        // Keep checking speeds until min_speed and max_speed cross each other
        while(min_speed <= max_speed){

            // Try the middle speed between min and max
            int mid = (min_speed + max_speed)/2;
            
            // Check if Koko can finish eating all piles at this middle speed
            if(canEat(piles, h , mid)== true){
                // This speed works, save it as our answer
                ans = mid ;

                // Now try to find an even smaller (slower) speed
                // so move max_speed to left of mid
                max_speed = mid-1 ;

            }else{
                // This speed is too slow (takes too many hours)
                // We need a faster speed, so move min_speed to right of mid
                min_speed = mid+1;
            }

        }
        // Return the smallest speed that worked
        return ans;
    }

    // Helper function: checks if Koko can finish with this 'speed' within 'h' hours
    public boolean canEat(int[] piles , int h , int speed){

        // Count total hours needed. Use long because total can be very big.
        long hours = 0;

        // Go through each pile one by one
        for(int i = 0 ; i < piles.length ; i++){
            
            // For this pile:
            // 1. (double) makes division give decimals (e.g. 7 / 3 = 2.33 instead of 2)
            // 2. Math.ceil rounds that decimal UP to the next full number (e.g. 2.33 becomes 3.0)
            // 3. (int) turns that decimal back into a whole number (3.0 becomes 3)
            // Then add these hours to total hours
            hours = hours + (int)Math.ceil(  (double)piles[i]/speed );
        }

        // If total hours is less than or equal to allowed hours, speed is enough
        if(hours<=h){
            return true;
        }
        // Otherwise speed is too slow
        return false;

    }
}