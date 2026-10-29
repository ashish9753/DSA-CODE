class Solution {
    public boolean divideArray(int[] nums) {
        int n = nums.length;
        int pair = n / 2;

        Arrays.sort(nums);
        for (int i = 0; i < n; i += 2) {
            if (nums[i] != nums[i + 1]) {
                return false;
            }
        }
        return true;
    }
}