class Solution {
    public int maxProduct(int[] nums) {
        int firstmax = 0;
        int secmax = 0;
        for(int i: nums){
            if(i >= firstmax){
                secmax = firstmax;
                firstmax = i;
            }
            else if(i < firstmax && i > secmax){
                secmax = i;
            }
        }
        return ((firstmax-1) * (secmax - 1));
    }
}