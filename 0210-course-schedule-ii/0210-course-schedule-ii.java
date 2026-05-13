class Solution {

    // Check Cycle using DFS
    public boolean DFS(int curr, List<List<Integer>> adj,
                       boolean[] visited, boolean[] recPath) {

        visited[curr] = true;
        recPath[curr] = true;

        for (int neb : adj.get(curr)) {

            if (visited[neb] == false) {

                if (DFS(neb, adj, visited, recPath)) {
                    return true;
                }

            }
            // Cycle found
            else if (recPath[neb]) {
                return true;
            }
        }

        recPath[curr] = false;

        return false;
    }

    // Topological Sort DFS
    public void DFS(int curr, boolean[] visited,
                    Stack<Integer> st,
                    List<List<Integer>> adj) {

        visited[curr] = true;

        for (int neb : adj.get(curr)) {

            if (visited[neb] == false) {
                DFS(neb, visited, st, adj);
            }
        }

        st.push(curr);
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int V = numCourses;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // v -> u
        for (int[] edge : prerequisites) {

            int u = edge[0];
            int v = edge[1];

            adj.get(v).add(u);
        }

        // STEP 1 : Check Cycle
        boolean[] visited = new boolean[V];
        boolean[] recPath = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (visited[i] == false) {

                if (DFS(i, adj, visited, recPath)) {
                    return new int[0];
                }
            }
        }

        // STEP 2 : Topological Sort
        Stack<Integer> st = new Stack<>();

        visited = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (visited[i] == false) {
                DFS(i, visited, st, adj);
            }
        }

        // STEP 3 : Store Answer
        int[] result = new int[V];

        int idx = 0;

        while (!st.isEmpty()) {
            result[idx++] = st.pop();
        }

        return result;
    }
}