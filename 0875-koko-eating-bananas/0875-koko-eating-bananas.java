class Solution {
    public boolean isPosible(int[] arr, int mid, int h){
        long time = 0;
        for(int i: arr){
            time += (i + mid-1)/mid;
        }
        return time <= h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = (int)1e9;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/ 2;
            if(isPosible(piles, mid, h)){
                hi = mid-1;
                ans = mid;
            }
            else{
                lo = mid + 1;
            }
        }
        return ans;
    }
}