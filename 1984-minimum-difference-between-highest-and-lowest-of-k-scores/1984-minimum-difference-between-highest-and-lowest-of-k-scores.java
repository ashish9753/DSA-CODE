class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);

        int min = Integer.MAX_VALUE;
        int left = 0;

        for(int right = k-1; right < nums.length; right++){
            min = Math.min(nums[right] - nums[left], min);
            left++;
        }

        return min;
    }
}