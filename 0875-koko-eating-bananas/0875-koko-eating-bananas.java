class Solution {
    boolean func (int mid, int[] piles, int h){
        long hours = 0;
        for(int i = 0; i<piles.length; i++){
            hours += (piles[i]+mid-1)/mid;
        }
        
        return hours<=h;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1;
        int hi = (int)1e9;
        int ans = -1;
        while(lo <= hi){
            int mid = (lo+hi)/2;
            if(func(mid, piles,h)){
                ans = mid;
                hi= mid-1;
            }
            else lo = mid+1;
        }
        return ans;
    }
}