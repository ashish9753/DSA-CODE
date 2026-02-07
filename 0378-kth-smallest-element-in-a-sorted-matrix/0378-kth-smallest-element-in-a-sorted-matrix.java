class Solution {

    public int count(int[][] matrix, int val){
        int c = 0, r = matrix.length;

        for(int i = 0; i < r; i++){
            int lo =0;
            int hi = r;
            while(lo < hi){
                int mid = lo + (hi - lo)/2;
                if(matrix[i][mid] <= val){
                    lo = mid+1;
                }
                else{
                    hi = mid;
                }
            }
            c += lo;
        }
        return c;
    }


    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int lo = matrix[0][0];
        int hi = matrix[n-1][n-1];
        while(lo < hi){
            int mid = lo + (hi - lo)/2;
            int c = count(matrix, mid);
            
            if(c < k){
                lo = mid+1;
            }
            else {
                hi = mid;
            }
        }
        return lo;
    }
}