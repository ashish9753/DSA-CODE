class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        //sum without missing
        int sum1 = (n * (n+1))/2;
        int sum2 = 0;
        //sum prest element in array;
        for(int i: nums){
            sum2 += i;
        }
        return sum1-sum2;
    }
}