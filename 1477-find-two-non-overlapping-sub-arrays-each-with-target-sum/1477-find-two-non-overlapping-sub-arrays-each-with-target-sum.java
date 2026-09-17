class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int INF = 1000000;

        // best[i] = minimum length of a valid subarray
        // completely inside arr[0 ... i]
        int[] best = new int[n];

        Arrays.fill(best, INF);

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        int prefix = 0;
        int ans = INF;
        int minLen = INF;

        for (int i = 0; i < n; i++) {
            prefix += arr[i];

            // If prefix - target exists,
            // subarray (prev+1 ... i) has sum = target
            if (map.containsKey(prefix - target)) {
                int prev = map.get(prefix - target);
                int len = i - prev;

                // Previous valid subarray must end before prev
                if (prev >= 0 && best[prev] != INF) {
                    ans = Math.min(ans, len + best[prev]);
                }

                // This is the shortest valid subarray ending at i
                minLen = Math.min(minLen, len);
            }

            // Best valid subarray up to index i
            if (i > 0) {
                best[i] = best[i - 1];
            }

            best[i] = Math.min(best[i], minLen);

            map.put(prefix, i);
        }

        return ans == INF ? -1 : ans;
    }
}