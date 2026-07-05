class Solution {
    public int[] maxSubsequence(int[] nums, int k) {
        int n = nums.length;
        ArrayList<Integer> result = new ArrayList<>();

        int[][] arr = new int[n][2];
        for(int i = 0; i<nums.length; i++){
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        Arrays.sort(arr, (a,b)->  Integer.compare(b[0], a[0]));

        int arr1[][] = new int[k][2];
        for(int i = 0; i <k; i++){
            arr1[i][0] = arr[i][0];
            arr1[i][1] = arr[i][1];
        }

        Arrays.sort(arr1, (a, b) -> Integer.compare(a[1], b[1]));

        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = arr1[i][0];
        }

        return ans;
    }
}