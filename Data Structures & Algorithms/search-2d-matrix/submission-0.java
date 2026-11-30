class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int startRow = 0;
        int startCol = 0;
        int lastRow = m-1;
        int lastCol = n-1;

        boolean flag = false;
        while( (startRow <= lastRow) && !flag){
            int midRow = startRow + (lastRow - startRow)/2;
            int startRange = matrix[midRow][0];
            int endRange = matrix[midRow][n-1];
            if(target >= startRange && target <= endRange){
                flag = true;
            }
            else if(target < startRange){
                lastRow = midRow - 1;
            }
            else{
                startRow = midRow + 1;
            }

            if(flag){
                while(startCol <= lastCol){
                int midCol = startCol + (lastCol - startCol)/2;
                int tempCol = matrix[midRow][midCol];
                if(tempCol == target) return true;
                else if(tempCol > target){
                    lastCol = midCol - 1;
                }
                else{
                    startCol = midCol + 1;
                }
            }
            }
            
        }

        return false;
    }
}
