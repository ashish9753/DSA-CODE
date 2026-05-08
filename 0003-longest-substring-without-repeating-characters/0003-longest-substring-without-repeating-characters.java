class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int count = 0;
        HashSet<Character> set = new HashSet<>();
        int i = 0, j = 0;
        while(i < s.length()){
            if(!set.contains(s.charAt(i))){
                count++;
                set.add(s.charAt(i));
                max = Math.max(max, count);
                i++;
            }
            else{
                set.remove(s.charAt(j));
                count--;
                j++;
            }
        }
        return max;
    }
}