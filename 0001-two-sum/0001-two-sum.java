class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] result = new int[2];

        for(int i = 0; i<nums.length; i++){
            int req = target - nums[i];
            if(map.containsKey(req)){
                result[0] = map.get(req);
                result[1] = i;
                return result;
            }
            else{
                map.put(nums[i], i);
            }
        }

        return result;
    }
}