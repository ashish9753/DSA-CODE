class Solution {
    static int firstPosition(int[] nums, int target){
        int lo = 0;
        int hi = nums.length-1;
        int ans = -1;
        while(lo <= hi){
            int mid = lo+(hi - lo)/2;
            if(nums[mid] == target){
                ans = mid;
                hi = mid -1;
            }
            else if(target > nums[mid]){
                lo = mid+1;
            }
            else{
                hi = mid-1;
            }
        }
        return ans;
    }
    static int lastPosition(int[] nums, int target){
        int lo = 0;
        int hi = nums.length-1;
        int ans = -1;
        while(lo <= hi){
            int mid = lo+(hi - lo )/2;
            if(nums[mid] == target){
                ans = mid;
                lo = mid+1;
            }
            else if(target > nums[mid]){
                lo = mid+1;
            }
            else{
                hi = mid-1;
            }
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[2];
        result[0] = firstPosition(nums, target);
        result[1] = lastPosition(nums, target);
        return result;
    }
}