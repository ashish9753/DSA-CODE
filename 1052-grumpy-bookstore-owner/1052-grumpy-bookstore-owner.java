class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int max = Integer.MAX_VALUE;
        int sum = 0;

        int left = 0;
        int right = 0;

        for(int i = 0; i<grumpy.length; i++){
            if(grumpy[i] == 0){
                sum  += customers[i];
            }
        }

        max = sum;

        while(right < minutes){
            if(grumpy[right] == 1){
                sum += customers[right];
            }
            right++;
        }

        max = Math.max(sum, max);

        while(right < grumpy.length){
            if(grumpy[left] == 1) sum -= customers[left];
            left++;

            if(grumpy[right] == 1) sum += customers[right];
            max = Math.max(sum, max);
            right++;
        }

        return max;
    }
}