class Solution {
    public int atMost(int[] nums, int k){
        int left = 0;
        int countodd = 0;
        int count = 0;
        for(int right = 0; right < nums.length; right++){
            if(nums[right]%2 != 0) countodd++;
            while(countodd > k){
                if (nums[left] % 2 != 0) {
                    countodd--;
                }

                left++;
            }
            count += (right - left +1);
        }
        return count;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
}