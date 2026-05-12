class Solution {

    public boolean DFS(int curr, List<List<Integer>> adj, boolean[] visited, boolean[] recPath){

        visited[curr] = true;
        recPath[curr] = true;

        for(int neb: adj.get(curr)){
            if(visited[neb] == false){
                if (DFS(neb, adj, visited, recPath)) {
                    return true;
                }
            }
            // If already in current recursion path -> cycle
            else if (recPath[neb]) {
                return true;
            }
        }
        // Backtracking
        recPath[curr] = false;

        return false;

    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int V = numCourses;
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<V; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge: prerequisites){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
        }

        boolean[] visited = new boolean[V];
        boolean[] recPath = new boolean[V];

        for(int i = 0; i<V; i++){
            if(visited[i] == false){
                if(DFS(i, adj, visited, recPath)){
                    return false;
                }
            }
        }
        return true;
        
    }
}