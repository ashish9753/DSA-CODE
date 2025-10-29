class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i: nums){
            set.add(i);
        }
        int max = 0;
        for(int i: set){
            if(!set.contains(i-1)){
                int count = 0;
                int x = i;
                while(set.contains(x)){
                    count++;
                    x++;
                }
                max = Math.max(count, max);
            }
        }
        return max;
    }
}