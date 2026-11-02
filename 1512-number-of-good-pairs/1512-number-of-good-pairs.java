class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int ans = 0;

        for(int i= nums.length-1; i>=0; i--){
            int count = map.getOrDefault(nums[i], 0);
            ans += count;

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        return ans;
    }
}