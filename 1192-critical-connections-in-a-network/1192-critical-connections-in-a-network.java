class Solution { //Tarjan's Algorithm 
    private int timer = 0;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build undirected graph
        for (List<Integer> edge : connections) {
            int u = edge.get(0), v = edge.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[] disc = new int[n];
        int[] low = new int[n];
        Arrays.fill(disc, -1); // -1 marks unvisited nodes

        List<List<Integer>> bridges = new ArrayList<>();
        
        // Graph is connected per problem statement, so starting at 0 visits all nodes
        dfs(0, -1, disc, low, adj, bridges);
        
        return bridges;
    }

    private void dfs(int u, int parent, int[] disc, int[] low, 
                     List<List<Integer>> adj, List<List<Integer>> bridges) {
        disc[u] = low[u] = timer++;

        for (int v : adj.get(u)) {
            if (v == parent) {
                continue; // Ignore the edge we just came from
            }

            if (disc[v] == -1) { // v is unvisited (Tree Edge)
                dfs(v, u, disc, low, adj, bridges);
                low[u] = Math.min(low[u], low[v]);

                // Bridge check: v cannot reach u or any ancestor of u
                if (low[v] > disc[u]) {
                    bridges.add(Arrays.asList(u, v));
                }
            } else { // v is already visited (Back Edge)
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }
}