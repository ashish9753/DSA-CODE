class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set = new HashSet<>();

        for (String word : emails) {

            String s = "";
            int i = 0;

            while (i < word.length()) {
                if (word.charAt(i) == '+' || word.charAt(i) == '@') break;

                if (word.charAt(i) != '.') {
                    s += word.charAt(i);
                }

                i++;
            }

            while (i < word.length()) {
                if (word.charAt(i) == '@') break;
                i++;
            }

            s = s + word.substring(i);
            set.add(s);
        }

        return set.size();
    }
}