class Solution {
    public int mySqrt(int x) {
        long ans = 0;
        int lo = 1;
        int hi = x;
        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            long sqr = ( long)mid*mid;
            if(sqr == x){
                return mid;
            }
            else if(sqr > x){
                hi = mid-1;
            }
            else if(sqr < x){
                ans = mid;
                lo = mid+1;
            }
        }
        return (int)ans;
    }
}