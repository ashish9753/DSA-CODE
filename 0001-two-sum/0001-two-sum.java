class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int requred = target - nums[i];
            if(map.containsKey(requred)){
                result[0] = i;
                result[1] = map.get(requred);
                return result;
            }
            else{
                map.put(nums[i], i);
            }
        }
        return result;
    }
}