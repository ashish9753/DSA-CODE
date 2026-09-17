class Solution {

    public boolean isPosible(int[] nums, int mid, int k) {
        int sum = 0;
        int total = 1;

        for (int i = 0; i < nums.length; i++) {

            if (sum + nums[i] <= mid) {
                sum += nums[i];
            }
            else {
                total++;
                sum = nums[i];
            }
        }

        return total <= k;
    }

    public int splitArray(int[] nums, int k) {

        int lo = 0;
        int hi = 0;

        for (int i : nums) {
            lo = Math.max(lo, i);
            hi += i;
        }

        int ans = -1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (isPosible(nums, mid, k)) {
                ans = mid;
                hi = mid - 1;
            }
            else {
                lo = mid + 1;
            }
        }

        return ans;
    }
}