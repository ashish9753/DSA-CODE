class Solution {
    static void merge(int[] nums, int low, int mid, int hi) {
        int n1 = mid - low + 1;
        int n2 = hi - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];

        for (int i = 0; i < n1; i++) left[i] = nums[low + i];
        for (int j = 0; j < n2; j++) right[j] = nums[mid + 1 + j];

        int i = 0, j = 0, k = low;
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                nums[k++] = left[i++];
            } else {
                nums[k++] = right[j++];
            }
        }

        while (i < n1) nums[k++] = left[i++];
        while (j < n2) nums[k++] = right[j++];
    }


    static void MergeSort(int[] nums, int low, int hi){
        if(low >= hi) return;
        int mid = low+(hi-low)/2;
        MergeSort(nums, low, mid);
        MergeSort(nums, mid+1, hi);
        merge(nums, low, mid, hi);

    }
    public int[] sortArray(int[] nums) {
        int low = 0;
        int hi = nums.length-1;
        MergeSort(nums, low, hi);
        return nums;

    }
}