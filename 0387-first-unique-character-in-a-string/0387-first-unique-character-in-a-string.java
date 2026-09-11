class Solution {
    public int firstUniqChar(String s) {
        int[] arr = new int[26];

        for(int i : s.toCharArray()){
            int idx = i - 'a';
            arr[idx]++;
        }

        for(int i = 0; i<s.length(); i++){
            int idx = s.charAt(i) - 'a';

            if(arr[idx] == 1) return i;
        }

        return -1;
    }
}