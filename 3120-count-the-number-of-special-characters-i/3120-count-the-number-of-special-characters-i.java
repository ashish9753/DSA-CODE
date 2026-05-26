class Solution {
    public int numberOfSpecialChars(String word) {
        int[] small = new int[26];
        int[] cap = new int[26];

        for(char i : word.toCharArray()){
            if(Character.isUpperCase(i)){
                cap[i - 'A']++;
            }
            else{
                small[i - 'a']++;
            }
        }
        int count = 0;
        for(int i = 0; i<26; i++){
            if(small[i] != 0 && cap[i] != 0) count++;
        }
        return count;
    }
}