class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        for(int i: set){
            if(!set.contains(i-1)){
                int count = 0;
                int var = i;
                while(set.contains(var)){
                    count++;
                    var++;
                }
                max = Math.max(count, max);
            }
        }
        return max;
    }
}