class Solution {
    public boolean checker(int[] nums, boolean even){
        if(even){
            for(int i = 0; i<nums.length; i++){
                if(nums[i] % 2 != 0) return false;
            }
        }
        else{
            for(int i = 0; i<nums.length; i++){
                if(nums[i] % 2 == 0) return false;
            }
        }
        return true;
    }

    

    public boolean uniformArray(int[] nums1) {
        boolean evencheck = checker(nums1, (nums1[0]%2 == 0));
        if(evencheck) return true;

        boolean oddchecker = checker(nums1, (nums1[0]%2 != 0));
        if(oddchecker) return true;

        for(int i =0; i<nums1.length-1; i++){
            nums1[i] -= nums1[i+1];
        }
        evencheck = checker(nums1, (nums1[0]%2 == 0));
        if(evencheck) return true;

        oddchecker = checker(nums1, (nums1[0]%2 != 0));
        if(oddchecker) return true;

        return true;
    }
}