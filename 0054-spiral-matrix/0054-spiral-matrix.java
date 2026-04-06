class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        int r = matrix.length; 
        int c = matrix[0].length;
        int left = 0, right = c-1;
        int top = 0, bot = r-1;

        while(top <= bot && left <= right){
            for(int i = left; i <= right; i++){
                result.add(matrix[top][i]);
            }
            top++;

            for(int i = top; i <= bot; i++){
                result.add(matrix[i][right]);
            }
            right--;

            if(top <= bot){
                for(int i = right; i >= left; i--){
                    result.add(matrix[bot][i]);
                }
                bot--;
            }
            if(left <= right){
                for(int i = bot; i >= top; i--){
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }
}