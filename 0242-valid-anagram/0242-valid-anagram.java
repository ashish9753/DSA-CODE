class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        char[] arr = new char[26];
        for(int i = 0; i<s.length(); i++){
            int idx = s.charAt(i) - 'a';
            int idx1 = t.charAt(i) - 'a';
            arr[idx]++;
            arr[idx1]--;
        }

        for(int i = 0; i<26; i++){
            if(arr[i] != 0) return false;
        }
        return true;
    }
}