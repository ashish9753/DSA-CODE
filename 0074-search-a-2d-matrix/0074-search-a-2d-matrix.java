class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length-1;
        while(row < matrix.length && col >= 0){
            int currect = matrix[row][col]; //curect element
            if(currect == target){
                return true;
            }
            else if(currect > target){
                col--;
            }
            else{
                row++;
            }
        }
        return false;
    }
}