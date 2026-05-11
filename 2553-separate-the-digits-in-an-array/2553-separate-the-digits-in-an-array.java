class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> result = new ArrayList<>();
        for(int i = nums.length-1; i>= 0; i--){
            int curr = nums[i];
            while(curr != 0){
                int last = curr%10;
                result.add(0, last);
                curr = curr/10;
            }
        }
        int[] ans = new int[result.size()];
        int j = 0;
        for(int i: result){
            ans[j] = i;
            j++;
        }
        return ans;
    }
}