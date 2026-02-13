class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        int pointer = 0;
        while(pointer < s1.length()){
            if(s1.charAt(pointer) == s2.charAt(pointer)) pointer++;
            else break;
        }
        return pointer == 0 ? "" : s1.substring(0, pointer);
    }
}