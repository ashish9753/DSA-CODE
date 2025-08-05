class Solution {
    static boolean fun(int[] w, int d, int mid) {
        int days = 1;
        int load = 0;
        for (int i = 0; i < w.length; i++) {
            if (w[i] + load > mid) {
                days++;
                load = w[i];
            } else {
                load += w[i];
            }
        }
        return days <= d;
    }

    public int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);
            hi += w;
        }

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (fun(weights, days, mid)) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}