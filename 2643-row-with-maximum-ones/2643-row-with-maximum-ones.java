class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int maxOnes = 0;
        int rowIndex = 0;

        for (int i = 0; i < mat.length; i++) {
            int count = 0;

            int j = 0, k = mat[0].length - 1;
            while (j <= k) {
                if (j == k) {
                    if (mat[i][j] == 1)
                        count++;
                } else {
                    if (mat[i][j] == 1)
                        count++;
                    if (mat[i][k] == 1)
                        count++;
                }
                j++;
                k--;
            }

            if (count > maxOnes) {
                maxOnes = count;
                rowIndex = i;
            }
        }

        return new int[] { rowIndex, maxOnes };
    }
}