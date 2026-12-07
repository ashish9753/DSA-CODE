class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int n = tokens.length;

        int max = 0;

        int i = 0; 
        int j = n-1;

        int count = 0;

        while(i <= j){

            if(tokens[i] <= power){
                power -= tokens[i];
                count++;
                i++;
            }
            else if(count > 0 && i<j){
                power += tokens[j];
                j--;
                count--;
            }
            else{
                break;
            }

            max = Math.max(count, max);
        }

        return max;
    }
}