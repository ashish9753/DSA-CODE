class Solution {
    public int minimumLength(String s) {
        int[] arr = new int[26];

        for(char c : s.toCharArray()){
            int idx = c - 'a';

            arr[idx]++;
        }

        int total = 0;

        for(int i = 0; i<26; i++){
            if(arr[i] != 0){
                total += arr[i] % 2 == 0 ? 2 : 1;
            }
        }

        return total;
    }
}