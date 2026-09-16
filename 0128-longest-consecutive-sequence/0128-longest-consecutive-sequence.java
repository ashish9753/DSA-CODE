class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int max = 0;

        for(int i: nums){
            set.add(i);
        }

        for(int i: set){
            if(!set.contains(i-1)){
                int temp = i;
                int count = 0;
                while(set.contains(temp++)) count++;
                max = Math.max(max, count);
            }
        }
        return max;
    }
}