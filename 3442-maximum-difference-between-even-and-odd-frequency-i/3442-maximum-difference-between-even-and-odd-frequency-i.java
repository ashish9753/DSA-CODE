class Solution {
    public int maxDifference(String s) {
        char[] freq = new char[26];

        for(char ch: s.toCharArray()){
            int idx = ch - 'a';
            freq[idx] += 1;
        }


        int minEven = Integer.MAX_VALUE;
        int maxOdd = Integer.MIN_VALUE;

        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0) continue;

            if (freq[i] % 2 == 0) {
                minEven = Math.min(minEven, freq[i]);
            } else {
                maxOdd = Math.max(maxOdd, freq[i]);
            }
        }


        return maxOdd - minEven;
    }
}