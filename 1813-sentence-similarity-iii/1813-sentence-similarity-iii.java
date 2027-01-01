class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {

        String[] s1 = sentence1.split(" ");
        String[] s2 = sentence2.split(" ");

        int p1 = 0;
        int p2 = 0;

        while (p1 < s1.length && p1 < s2.length &&
               s1[p1].equals(s2[p2])) {
            p1++;
            p2++;
        }

        int r1 = s1.length - 1;
        int r2 = s2.length - 1;

        while (r1 >= p1 && r2 >= p2 &&
               s1[r1].equals(s2[r2])) {
            r1--;
            r2--;
        }

        return r1 < p1 || r2 < p2;
    }
}