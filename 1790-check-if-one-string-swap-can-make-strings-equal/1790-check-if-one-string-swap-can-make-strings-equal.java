class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int[] freq = new int[26];

        if(s1.length() != s2.length()) return false;

        for(int i = 0; i<s1.length(); i++){
            int idx1 = s1.charAt(i) - 'a';
            int idx2 = s2.charAt(i) - 'a';

            freq[idx1]++;
            freq[idx2]--;
        }

        for(int i: freq){
            if(i != 0) return false;
        }

        int count = 0;

        for(int i = 0; i<s1.length(); i++){
            if(s1.charAt(i) != s2.charAt(i)) count++;
        }

        return count <= 2;
    }
}