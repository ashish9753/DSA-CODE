class Solution {
    
    // Swap function
    public void swap(int[] arr, int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    // Reverse function
    public void reverse(int[] arr, int lo, int hi){
        while(lo < hi){
            swap(arr, lo, hi);
            lo++;
            hi--;
        }
    }

    public void nextPermutation(int[] nums) {

        int n = nums.length;

        // Step 1: Find first decreasing element from right
        int i = n - 2;
        while(i >= 0 && nums[i] >= nums[i+1]) {
            i--;
        }

        // Step 2: Find just greater element and swap
        if(i >= 0){
            int j = n - 1;
            while(nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }

        // Step 3: Reverse the remaining part
        reverse(nums, i + 1, n - 1);
    }
}