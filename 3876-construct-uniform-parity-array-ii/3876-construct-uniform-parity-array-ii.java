class Solution {
    public boolean uniformArray(int[] nums1) {
        int smallest = Integer.MAX_VALUE;
        for(int i : nums1){
            smallest = Math.min(smallest, i);
        }

        if(smallest % 2 != 0) return true;

        for(int i : nums1){
            if(i % 2 != 0) return false;
        }
        return true;
    }
}