class Solution {
    public boolean isPalindrome(String s) {
        s = s.trim();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length(); i++){
            char c = Character.toLowerCase(s.charAt(i));
            if(Character.isLetterOrDigit(c)){
                sb.append(c);
            }
        }
        StringBuilder sb1 = new StringBuilder(sb);
        sb1.reverse();
        return sb.toString().equals(sb1.toString());
    }
}