class Solution {
    public boolean rotateString(String s, String goal) {
        StringBuilder sb = new StringBuilder(s);

        int i= 0;
        while(i < s.length()){
            char first = sb.charAt(0);
            sb.deleteCharAt(0);
            sb.append(first);
            if(goal.equals(sb.toString())) return true;
            i++;
        }
        return false;
    }
}