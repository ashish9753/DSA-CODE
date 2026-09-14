class Solution {
    public boolean isAnagram(String s, String t) {
        int[] arr = new int[26];

        if(s.length() != t.length()) return false;

        for(int i = 0; i<s.length(); i++){
            int idx1 = s.charAt(i) - 'a';
            int idx2 = t.charAt(i) - 'a';

            arr[idx1]++;
            arr[idx2]--;

        }

        for(int i = 0; i< 26; i++){
            if(arr[i] != 0) return false;
        }

        return true;
    }
}