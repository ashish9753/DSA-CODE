class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int max = Integer.MIN_VALUE;
        int n = nums.length;

        for(int i = 0; i<n; i++){
            max = Math.max(max, nums[i]);
            System.out.println("max" + max);
            int min = Integer.MAX_VALUE;

            for(int j = i; j<n; j++){
                min = Math.min(min, nums[j]);
            }
            System.out.print("max" + min);


            if((max - min) <= k) return i;
        }
        return -1;
        
    }
}