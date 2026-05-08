class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int n = cardPoints.length;

        int left = k - 1;
        int right = n - 1;

        int window = 0;
        int max = 0;

        for (int i = 0; i < k; i++) {
            window += cardPoints[i];
        }

        max = window;

        while (left >= 0) {

            window -= cardPoints[left];
            window += cardPoints[right];

            max = Math.max(max, window);

            left--;
            right--;
        }

        return max;
    }
}