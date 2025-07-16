class Solution {
    //first
    static int FirstPosition(int[] nums, int target){
        int n = nums.length;
        int lo = 0;
        int hi = n-1;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(nums[mid] == target){
                ans = mid;
                hi = mid-1;
            }
            else if(nums[mid] < target){
                lo = mid + 1;
            }
            else{
                hi = mid - 1;
            }
        }
        return ans;
    }

    //last
    static int LastPosition(int[] nums, int target){
        int n = nums.length;
        int lo = 0;
        int hi = n-1;
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo)/2;
            if(nums[mid] == target){
                ans = mid;
                lo = mid+1;
            }
            else if(nums[mid] > target){
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return ans;
    }

    public int[] searchRange(int[] nums, int target) {
        int[] result = new int[2];
        result[0] = FirstPosition(nums, target);
        result[1] = LastPosition(nums, target);
        return result;
    }
}