class Solution {
    public int mySqrt(int x) {
        if (x == 0 || x == 1) return x;

        int lo = 1;
        int hi = x;
        int ans = 1;
        while(lo <  hi){
            int mid = lo + (hi -lo)/2;

            long sqr = (long)mid*mid;
            if(sqr == x){
                return mid;
            }
            else if(sqr > x){
                hi = mid;
            }
            else{
                ans = mid;
                lo = mid+1;
            }
        }
        return ans;
    }
}