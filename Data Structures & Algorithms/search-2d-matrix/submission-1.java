class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int startRow = 0;
        int startCol = 0;
        int lastRow = m-1;
        int lastCol = n-1;
        int midRow = 0;

        boolean flag = false;
        while( (startRow <= lastRow) && !flag){
            int temp = startRow + (lastRow - startRow)/2;
            int startRange = matrix[temp][0];
            int endRange = matrix[temp][n-1];
            if(target >= startRange && target <= endRange){
                flag = true;
                midRow = temp;
            }
            else if(target < startRange){
                lastRow = temp - 1;
            }
            else{
                startRow = temp + 1;
            }
            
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

        return false;
    }
}
