class Solution {
    public String longestCommonPrefix(String[] strs) {
        if(strs.length <= 0){
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String s = strs[0];
        for(int i=0; i<s.length(); i++){
            char temp = s.charAt(i);
            for(int j=1; j<strs.length; j++){
                if (i >= strs[j].length() || strs[j].charAt(i) != temp) {
                    return sb.toString();
                }
            }
            sb.append(temp);
        }
        return sb.toString();
    }
}