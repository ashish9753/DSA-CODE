class Solution {
    public int tribonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        List<Integer> result = new ArrayList<>();
        result.add(0);
        result.add(1);
        result.add(1);

        for (int i = 3; i <= n; i++) {
            result.add(result.get(i - 1) + result.get(i - 2) + result.get(i - 3)); 
        }

        return result.get(n);
    }
}