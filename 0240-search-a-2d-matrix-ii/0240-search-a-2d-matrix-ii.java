class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        int i = 0, j = col-1;

        while(i < row && j >= 0){
            int ele = matrix[i][j];

            if(ele == target) return true;

            else if(ele < target){
                i++;
            }
            else{
                j--;
            }
        }

        return false;
    }
}