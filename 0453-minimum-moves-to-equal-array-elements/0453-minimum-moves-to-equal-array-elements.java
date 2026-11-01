class Solution {
    public int minMoves(int[] nums) {
        int min = Integer.MAX_VALUE;

        for(int i: nums){
            min = Math.min(min, i);
        }

        int sumOfDiff = 0;

        for(int i: nums){
            sumOfDiff += (i - min);
        }

        return  sumOfDiff;
    }
}