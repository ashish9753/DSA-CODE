class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] freq = new int[26];

        for(char c: magazine.toCharArray()){
            int idx = c - 'a';
            freq[idx]++;
        }

        for(char c: ransomNote.toCharArray()){
            int idx = c - 'a';

            if(freq[idx] == 0) return false;

            freq[idx]--;
        }

        return true;
    }
}