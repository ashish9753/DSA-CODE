import java.util.*;

class Solution {
    public int minimumEffort(int[][] tasks) {
        
        // Sort by (minimum - actual) descending
        Arrays.sort(tasks, (a, b) -> (b[1] - b[0]) - (a[1] - a[0]));
        
        int energy = 0;   // current energy
        int ans = 0;      // minimum initial energy needed
        
        for (int[] task : tasks) {
            int actual = task[0];
            int minimum = task[1];
            
            // If current energy is less than required
            if (energy < minimum) {
                ans += (minimum - energy);
                energy = minimum;
            }
            
            // Do the task
            energy -= actual;
        }
        
        return ans;
    }
}