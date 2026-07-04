import java.util.*;

class Solution {

    public boolean helper(int[] stones, int Curr_stone_idx, int prev_jump,
                          HashMap<Integer, Integer> map, Boolean[][] dp) {

        if (Curr_stone_idx == stones.length - 1)
            return true;

        if (dp[Curr_stone_idx][prev_jump] != null)
            return dp[Curr_stone_idx][prev_jump];

        boolean result = false;

        for (int next_jump = prev_jump - 1; next_jump <= prev_jump + 1; next_jump++) {

            if (next_jump > 0) {

                int next_stone = stones[Curr_stone_idx] + next_jump;

                if (map.containsKey(next_stone)) {
                    result = result || helper(stones, map.get(next_stone), next_jump, map, dp);
                }
            }
        }

        dp[Curr_stone_idx][prev_jump] = result;

        return result;
    }

    public boolean canCross(int[] stones) {

        if (stones[1] != 1)
            return false;

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < stones.length; i++) {
            map.put(stones[i], i);
        }

        Boolean[][] dp = new Boolean[stones.length][stones.length + 1];

        return helper(stones, 0, 0, map, dp);
    }
}