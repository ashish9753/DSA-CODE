class Solution {
    public int longestConsecutive(int[] nums) {
        int largest = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }
        for(int num: set){
            if(!set.contains(num-1)){
                int count = 0;
                int x = num;
                while(set.contains(x)){
                    x++;
                    count++;
                }
                largest = Math.max(largest, count);
            }
        }
        return largest;
    }
}