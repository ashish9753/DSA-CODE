class Solution {
    public int climbStairs(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        List<Integer> result = new ArrayList<>();
        result.add(1);
        result.add(1);

        for (int i = 2; i <= n; i++) {
            result.add(result.get(i - 1) + result.get(i - 2));
        }

        return result.get(n);
    }
}