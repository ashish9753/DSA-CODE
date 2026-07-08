class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        //ZERO aaya 1 bar;
        int prefixSum  = 0, count = 0;
        int n = nums.length;

        for(int i = 0; i<n; i++){
            prefixSum += nums[i];
            int remove = prefixSum - k;
            count += map.getOrDefault(remove, 0);
            map.put(prefixSum, map.getOrDefault(prefixSum, 0)+1);
        }
        return count;
    }
}