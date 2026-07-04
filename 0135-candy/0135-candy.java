class Solution {
    public int candy(int[] ratings) {
        int[] ans = new int[ratings.length];
        Arrays.fill(ans, 1);
        //for left to right
        for (int i = 1; i< ratings.length; i++){
            if(ratings[i] > ratings[i-1]){
                ans[i] = ans[i-1]+1;
            }
        }
        //
        for(int i = ratings.length-2; i>= 0; i--){
            if(ratings[i] > ratings[i+1]){
                ans[i] = Math.max(ans[i], ans[i + 1] + 1);
            }
        }
        int result = 0;
        for(int i: ans){
            result += i;
        }
        return result;
    }
}