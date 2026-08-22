class Solution {
    public int helper(int[] nums, int mid){
        int sum = 0;
        for(int i = 0; i<nums.length; i++){
            sum += (nums[i]+mid-1)/mid;
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int lo = 1;
        int hi = (int)1e9;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            int sum = helper(nums, mid);
            if(sum <= threshold) {
                ans = mid;
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return ans;
    }
}