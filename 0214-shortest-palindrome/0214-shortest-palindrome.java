class Solution {
    public String shortestPalindrome(String s) {
        String original = s;
        StringBuilder reverse = new StringBuilder(s);

        reverse.reverse();
        s = s + "₹" + reverse;

        int n = s.length();
        int i = 0;

        int[] arr = new int[n];

        for(int j = 1; j<n; j++){

            while (i > 0 && s.charAt(i) != s.charAt(j)) {
                i = arr[i - 1];
            }

            if (s.charAt(i) == s.charAt(j)) {
                i++;
            }

            arr[j] = i;
        }

        int longest = arr[n - 1];

        String remaining = original.substring(longest);

        return new StringBuilder(remaining).reverse().toString() + original;
    }
}