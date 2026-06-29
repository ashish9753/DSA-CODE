class Solution {
    public int findKthPositive(int[] nums, int k) {
        int lo = 0;
        int hi = nums.length -1;
        int ans = -1;
        while(lo <= hi){
            int mid = lo+(hi - lo)/2;
            int missing = nums[mid]-(mid+1);
            if(missing < k){
                lo = mid+1;
            }
            else{
                hi = mid-1;
            }
        }
        return lo + k;
    }
}