class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int min_speed = 1 ;
        
        int max_speed = 0;
        
        for(int p : piles){
            max_speed = Math.max(max_speed,p);
        }

            int ans = max_speed;
        while(min_speed <= max_speed){

            int mid = (min_speed + max_speed)/2;
            
            if(canEat(piles, h , mid)== true){
                ans = mid ;
                max_speed = mid-1 ;

            }else{
                min_speed = mid+1;
            }

        }
        return ans;
    }
    
    public boolean canEat(int[] piles , int h , int speed){

    long hours = 0;
    for(int i = 0 ; i < piles.length ; i++){
        hours = hours + (int)Math.ceil(  (double)piles[i]/speed );
    }
    if(hours<=h){
        return true;
    }
    return false;

}
}
