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
                int temp = i;
                while(set.contains(temp)){
                    count++;
                    temp++;
                }
                max = Math.max(max, count);
            }
        }
        return max;
    }
}