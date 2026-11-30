class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int left = 0 ; 
        int right = matrix.length-1;
        int mid = (right + left)/2;
        while(left <= right){

            mid = (right + left)/2;

            if(matrix[mid][0]==target){
                return true;
            }else if (matrix[mid][0] < target){
                left = mid + 1 ;
            }else{
                right = mid - 1;
            }

        }

         if (right < 0) {
            return false;
        }
        
        int row = right ; 
        left = 0 ; 
        right = matrix[row].length-1;
        
        while(left <= right){

            mid = (right + left)/2;

            if(matrix[row][mid]==target){
                return true;
            }else if (matrix[row][mid] < target){
                left = mid + 1 ;
            }else{
                right = mid - 1;
            }

        }
        

        return false ;
    }
}