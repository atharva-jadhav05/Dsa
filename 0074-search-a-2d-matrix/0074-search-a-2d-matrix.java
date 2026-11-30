class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        // =========================================================
        // STEP 1: FIND THE CORRECT ROW
        // =========================================================
        // We treat the first column of the matrix as a normal 1D array.
        // We are doing a binary search to find which row the target *could* be in.
        
        int left = 0; 
        int right = matrix.length - 1; // The last row index
        int mid = (right + left) / 2; // Just an initial value, gets updated in loop

        while(left <= right){
            mid = (right + left) / 2;

            // Check the first number of the middle row
            if(matrix[mid][0] == target){
                return true; // We got lucky and found it immediately
            } 
            // If the first number is smaller than target, the target must be 
            // in this row or a row below it. So we move down.
            else if (matrix[mid][0] < target){
                left = mid + 1;
            } 
            // If the first number is bigger than the target, the target 
            // must be in a row above. So we move up.
            else {
                right = mid - 1;
            }
        }
        
        // =========================================================
        // STEP 1.5: THE SAFETY NET
        // =========================================================
        // If the loop ends and 'right' is -1, it means the target is smaller 
        // than the very first element in the matrix. 
        // (Example: target = 0, but matrix[0][0] = 1). 
        // We must return false, otherwise matrix[-1] will crash the code.
        if (right < 0) {
            return false;
        }
        
        // =========================================================
        // STEP 2: SEARCH INSIDE THE ROW WE FOUND
        // =========================================================
        // When the first loop ends, 'right' automatically points to the 
        // correct row. Let's lock that row in.
        
        int row = right; 
        
        // Reset our pointers for a normal binary search inside this specific row.
        left = 0; 
        right = matrix[row].length - 1;
        
        while(left <= right){
            mid = (right + left) / 2;

            // Check the number in the middle of the row
            if(matrix[row][mid] == target){
                return true; // Found it!
            } 
            // Standard binary search: if too small, look right.
            else if (matrix[row][mid] < target){
                left = mid + 1;
            } 
            // Standard binary search: if too big, look left.
            else {
                right = mid - 1;
            }
        }

        // If we finish the second search and never found it, it's not in the matrix.
        return false;
    }
}

/*
=============================================================================
THE LOGIC IN STUPID SIMPLE ENGLISH (WITH EXAMPLE):
=============================================================================

Imagine this matrix:
[ 1,  3,  5,  7]
[10, 11, 16, 20]
[23, 30, 34, 60]

Target = 16.

--- STEP 1: FIND THE ROW ---
We only look at the first number of each row: [1, 10, 23].
- left = 0 (row 0), right = 2 (row 2).
- mid = 1. matrix[1][0] is 10.
- 10 is less than 16. So we move left to 2. (Target must be in row 1 or below).
- mid = (2+2)/2 = 2. matrix[2][0] is 23.
- 23 is greater than 16. So we move right to 1. (Target must be above row 2).
- Loop ends because left(2) > right(1).

Look at that! right is now pointing to Row 1.
Why? Because Row 1 is the LAST row that starts with a number smaller than 16. If 16 exists, it MUST be in Row 1.

--- STEP 1.5: SAFETY CHECK ---
What if target was 0? The loop would make right = -1. 
We check if right < 0, and if so, return false immediately. (No crash).

--- STEP 2: FIND THE TARGET IN THE ROW ---
Now we just do a standard binary search on Row 1: [10, 11, 16, 20].
- left = 0 (10), right = 3 (20).
- mid = 1. matrix[1][1] is 11.
- 11 is less than 16. left = 2.
- mid = (2+3)/2 = 2. matrix[1][2] is 16.
- 16 == 16. Return true!

=============================================================================
*/