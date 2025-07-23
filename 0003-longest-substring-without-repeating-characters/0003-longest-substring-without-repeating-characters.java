class Solution {
    public int lengthOfLongestSubstring(String s) {
        int temp = 0;
        int max = 0;
        HashSet<Character> set = new HashSet<>();
        int i = 0, j = 0;

        while (i < s.length()) {
            if (!set.contains(s.charAt(i))) {
                set.add(s.charAt(i));
                temp++;
                max = Math.max(max, temp);
                i++;
            } else {
                set.remove(s.charAt(j));
                j++;
                temp--;
            }
        }

        return max;
    }
}
