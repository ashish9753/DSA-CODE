class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        int[] smallest = nums1.length < nums2.length ? nums1 : nums2;
        int[] largest = nums1.length < nums2.length ? nums2 : nums1;

        int totalLength = smallest.length + largest.length;

        int lo = 0, hi = smallest.length;

        while (lo <= hi) {

            int mid1 = lo + (hi - lo) / 2;
            int mid2 = (totalLength + 1) / 2 - mid1;

            int l1 = (mid1 == 0) ? Integer.MIN_VALUE : smallest[mid1 - 1];
            int r1 = (mid1 == smallest.length) ? Integer.MAX_VALUE : smallest[mid1];

            int l2 = (mid2 == 0) ? Integer.MIN_VALUE : largest[mid2 - 1];
            int r2 = (mid2 == largest.length) ? Integer.MAX_VALUE : largest[mid2];

            if (l1 <= r2 && l2 <= r1) {

                // Even length
                if (totalLength % 2 == 0) {
                    return (Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
                }
                // Odd length
                else {
                    return Math.max(l1, l2);
                }
            }

            if (l1 > r2) {
                hi = mid1 - 1;
            } else {
                lo = mid1 + 1;
            }
        }

        return 0.0;
    }
}