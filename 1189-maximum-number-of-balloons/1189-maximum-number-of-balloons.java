class Solution {
    public int maxNumberOfBalloons(String text) {
        int[] arr = new int[26];

        for(char c: text.toCharArray()){
            int idx = c - 'a';
            arr[idx]++;
        }

        int min = Integer.MAX_VALUE;

        String find = "balloon";

        for(char c: find.toCharArray()){
            int idx = c - 'a';

            int count = 0;
            if(c == 'l' || c == 'o'){
                count = arr[idx]/2;
            }
            else{
                count = arr[idx];
            }
            min = Math.min(min, count);
        }

        return min;
    }
}