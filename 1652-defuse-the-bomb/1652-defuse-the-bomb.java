class Solution {
    public int[] decrypt(int[] code, int k) {

        int n = code.length;
        int[] result = new int[n];

        if (k == 0)
            return result;

        int[] arr = new int[n * 2];

        for (int i = 0; i < n * 2; i++) {
            arr[i] = code[i % n];
        }

        if (k > 0) {
            int sum = 0;

            for (int i = 1; i <= k; i++) {
                sum += arr[i];
            }

            for (int i = 0; i < n; i++) {
                result[i] = sum;

                sum -= arr[i + 1];
                sum += arr[i + k + 1];
            }
        }

        if (k < 0) {
            int sum = 0;
            for (int i = n + k; i < n; i++) {
                sum += arr[i];
            }

            for (int i = 0; i < n; i++) {
                result[i] = sum;

                sum -= arr[i + n + k];
                sum += arr[i + n];
            }
        }
        return result;
    }
}