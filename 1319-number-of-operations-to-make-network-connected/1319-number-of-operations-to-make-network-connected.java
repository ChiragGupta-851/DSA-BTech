class Solution {
    private int[] parent;
    private int[] rank;
    public int makeConnected(int n, int[][] connections) { //DSU 
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        int components = n;
        int extraEdges = 0;

        for (int[] conn : connections) {
            int u = conn[0];
            int v = conn[1];
            if (union(u, v)) {
                components--; // Merged two separate components
            } else {
                extraEdges++; // u and v already shared a root -> redundant edge
            }
        }

        int neededOperations = components - 1;
        return extraEdges >= neededOperations ? neededOperations : -1;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return false; // Already connected -> extra/redundant edge
        }

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }

        return true;
    }
}