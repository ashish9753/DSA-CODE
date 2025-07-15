class Solution {
    public int longestConsecutive(int[] nums) {
        int largest = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i <nums.length; i++){
            set.add(nums[i]);
        }
        for(int ptr: set){
            if(!set.contains(ptr-1)){
                int count = 1;
                int x = ptr;
                while(set.contains(x+1)){
                    x = x+1;
                    count++;
                }
                largest = Math.max(largest, count);
            }

        }
        return largest;
    }
}