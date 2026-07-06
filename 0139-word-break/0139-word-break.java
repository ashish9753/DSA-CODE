class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> wordset = new HashSet<>(wordDict);
        int maxlen = Integer.MIN_VALUE;

        for(String word: wordset){
            maxlen = Math.max(maxlen, word.length());
        }

        int n = s.length();
        boolean[] DP = new boolean[n+1];
        DP[0] = true;

        for(int i = 1; i<=n; i++){
            for(int j = i-1; j>= Math.max(0, i-maxlen); j--){
                if(DP[j] && wordset.contains(s.substring(j, i))){
                    DP[i] = true;
                    break;
                }
            }
        }
        return DP[n];
    }
}