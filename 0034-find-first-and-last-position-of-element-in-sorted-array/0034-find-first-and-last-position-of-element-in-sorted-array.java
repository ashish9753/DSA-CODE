class Solution {
    public int first(int[] arr, int tar){
        int lo = 0;
        int hi = arr.length - 1;
        int ans = -1;
        while(lo <= hi){
            int mid = (lo + hi) / 2;
            if(arr[mid] == tar){
                ans = mid;
                hi = mid - 1; 
            }
            else if(arr[mid] > tar){
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return ans;
    }

    public int last(int[] arr, int tar){
        int lo = 0;
        int hi = arr.length - 1;
        int ans = -1;
        while(lo <= hi){
            int mid = (lo + hi) / 2;
            if(arr[mid] == tar){
                ans = mid;
                lo = mid+1; 
            }
            else if(arr[mid] > tar){
                hi = mid - 1;
            }
            else{
                lo = mid + 1;
            }
        }
        return ans;
    }


    public int[] searchRange(int[] nums, int target) {
        int[] arr = new int[2];
        arr[0] = first(nums, target);
        arr[1] = last(nums, target);
        return arr;

    }
}