class Solution {
    boolean func(int mid, int[] nums, int th) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            res += (nums[i] + mid - 1) / mid;
        }
        return res <= th;
    }

    public int smallestDivisor(int[] nums, int threshold) {
        int lo = 1;
        int hi = (int)1e9;
        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (func(mid, nums, threshold)) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return ans;
    }
}