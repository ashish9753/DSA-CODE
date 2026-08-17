class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int small = 0;
        int total = 0;
        for(int i: nums){
            if(i == target) total++;
            if(i < target) small++;
        }

        ArrayList<Integer> result = new ArrayList<>();
        for(int i = small; i<small+total; i++){
            result.add(i);
        }
        return result;
    }
}