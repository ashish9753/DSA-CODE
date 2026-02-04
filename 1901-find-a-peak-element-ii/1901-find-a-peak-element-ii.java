class Solution {
    public int highestElementInColumn(int[][] mat, int mid) {
        int r = mat.length;
        int maxValue = -1;
        int index = -1;
        for (int i = 0; i < r; i++) {
            if (mat[i][mid] > maxValue) {
                maxValue = mat[i][mid];
                index = i;
            }
        }
        return index;
    }

    public int[] findPeakGrid(int[][] mat) {
        int r = mat.length, c = mat[0].length;
        int lo = 0;
        int hi = c - 1;
        while (lo <=  hi) {
            int mid = lo + (hi - lo) / 2;
            int maxRow = highestElementInColumn(mat, mid);
            int leftValue = mid - 1 >= 0 ? mat[maxRow][mid - 1] : -1;
            int rightValue = mid + 1 < c ? mat[maxRow][mid + 1] : -1;

            if (mat[maxRow][mid] > leftValue && mat[maxRow][mid] > rightValue) {
                return new int[] { maxRow, mid };
            } else if (mat[maxRow][mid] < leftValue) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }

        }
        return new int[] { -1, -1 };
    }
}