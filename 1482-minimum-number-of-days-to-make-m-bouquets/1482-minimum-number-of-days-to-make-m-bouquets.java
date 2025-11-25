class Solution {
    static boolean canMake(int[]bloomDay, int m, int k, int day){
        int flower = 0;
        int buq = 0;
        for(int b: bloomDay){
            if(b <= day){
                flower++;
                if(flower == k){
                    buq++;
                    flower = 0;
                }
            }
            else{
                flower = 0;
            }
        }
        return buq >= m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int lo = 0;
        int hi = (int)1e9;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (canMake(bloomDay, m, k, mid)){
                ans = mid;
                hi = mid-1;
            }
            else{
                lo = mid+1;
            }
        }
        return ans;
    }
}