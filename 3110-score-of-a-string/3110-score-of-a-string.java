class Solution {
    public int scoreOfString(String s) {
        int score = 0;

        for(int i = 1; i<s.length(); i++){
            int last = (int)s.charAt(i-1);
            int curr = (int)s.charAt(i);

            int sub = Math.abs(curr - last);
            score += sub;
        }

        return score;
    }
}