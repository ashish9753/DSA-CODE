class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;

        int[] freq = new int[26];

        int n = allowed.length();

        for(int i = 0; i<n; i++){
            int idx = allowed.charAt(i) - 'a';
            freq[idx]++;
        }

        for(String s: words){

            boolean checker = true;

            for(char c: s.toCharArray()){
                if(freq[c-'a'] == 0){
                    checker = false;
                    break;
                }
            }

            if(checker) count++;
        }

        return count;
    }
}