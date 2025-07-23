class Solution {
    public int lengthOfLongestSubstring(String s) {
        StringBuilder sb = new StringBuilder();
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            String current = sb.toString();

            if (current.contains(String.valueOf(ch))) {
                int index = current.indexOf(ch);
                sb = new StringBuilder(current.substring(index + 1));
            }

            sb.append(ch);
            max = Math.max(max, sb.length());
        }
        return max;
    }
}
