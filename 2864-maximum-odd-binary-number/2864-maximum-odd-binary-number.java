class Solution {
    public String maximumOddBinaryNumber(String s) {
        int count = 0;

        for (char c : s.toCharArray()) {
            if (c == '1') count++;
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length() - 1; i++) {
            if (count > 1) {
                result.append('1');
                count--;
            } else {
                result.append('0');
            }
        }

        result.append('1');

        return result.toString();
    }
}
