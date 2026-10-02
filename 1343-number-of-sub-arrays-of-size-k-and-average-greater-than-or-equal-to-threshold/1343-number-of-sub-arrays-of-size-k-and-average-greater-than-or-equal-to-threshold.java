class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left = 0;
        int right = 0;
        int sum = 0;

        int total = 0;

        while(right < arr.length && right < k){
            sum += arr[right];
            right++;
        }

        if(sum/k >= threshold) total++;

        while(right < arr.length){
            sum -= arr[left];
            left++;
            sum += arr[right];

            if(sum/k >= threshold) total++;
            right++;


        }

        return total;
        
    }
}