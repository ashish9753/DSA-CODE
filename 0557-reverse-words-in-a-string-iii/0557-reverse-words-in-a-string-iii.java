class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();

        String[] str = s.split("\\s+");

        for(String s1: str){
            String reverse = new StringBuilder(s1).reverse().toString();

            result.append(reverse);
            result.append(" ");
        }

        return result.toString().trim();
    }
}