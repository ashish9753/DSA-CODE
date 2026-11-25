class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int n = magazine.length();
        int[] freq = new int[26];

        for(int i = 0; i<n; i++){
            int idx1 = magazine.charAt(i) - 'a';
            freq[idx1]++;
        }

        for(char c: ransomNote.toCharArray()){
            int idx = c - 'a';

            if(freq[idx] == 0) return false;

            freq[idx]--;
        }

        return true;
    }
}