class Solution {
    public long isPossible(long mid) {
        return mid * (mid + 1) / 2;
    }

    public int arrangeCoins(int n) {
        int lo = 1;
        int hi = n;
        int ans = 1;

        while(lo < hi){
            int mid = lo+ (hi - lo)/2;

            if(isPossible(mid) <= n){
                ans = mid;
                lo = mid +1;
            }
            else{
                hi = mid;
            }
        }
        return ans;
    }
}