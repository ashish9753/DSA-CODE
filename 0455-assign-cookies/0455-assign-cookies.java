class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int count = 0;
        Arrays.sort(g);
        Arrays.sort(s);
        int lg = 0;
        int sg = 0;
        while(lg < g.length && sg < s.length){
            if(g[lg] <= s[sg]){
                count++;
                lg++;
                sg++;
            }
            else{
                sg++;
            }

        }
        return count;
    }
}