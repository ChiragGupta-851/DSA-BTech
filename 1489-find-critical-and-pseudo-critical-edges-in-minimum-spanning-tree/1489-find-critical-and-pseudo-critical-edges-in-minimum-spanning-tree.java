class Solution {
    static class DSU { //Kruskal's ALgorithm 
        int[] parent;
        int[] rank;
        int components;

        public DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            components = n;
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 1;
            }
        }

        public int find(int i) {
            if (parent[i] == i) return i;
            return parent[i] = find(parent[i]);
        }

        public boolean union(int x, int y) {
            int rootX = find(x);
            int rootY = find(y);
            if (rootX == rootY) return false;

            if (rank[rootX] < rank[rootY]) {
                parent[rootX] = rootY;
            } else if (rank[rootX] > rank[rootY]) {
                parent[rootY] = rootX;
            } else {
                parent[rootY] = rootX;
                rank[rootX]++;
            }
            components--;
            return true;
        }
    }
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        int m = edges.length;
        int[][] newEdges = new int[m][4];
        for (int i = 0; i < m; i++) {
            newEdges[i][0] = edges[i][0];
            newEdges[i][1] = edges[i][1];
            newEdges[i][2] = edges[i][2];
            newEdges[i][3] = i;
        }
        Arrays.sort(newEdges, (a, b) -> Integer.compare(a[2], b[2]));
        int minCost = buildMST(n, newEdges, -1, -1);
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudoCritical = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int originalIdx = newEdges[i][3];

            if (buildMST(n, newEdges, i, -1) > minCost) {
                critical.add(originalIdx);
            } 
            else if (buildMST(n, newEdges, -1, i) == minCost) {
                pseudoCritical.add(originalIdx);
            }
        }
        return Arrays.asList(critical, pseudoCritical);
    }
    private int buildMST(int n, int[][] edges, int skipEdge, int forceEdge) {
        DSU dsu = new DSU(n);
        int weight = 0;

        if (forceEdge != -1) {
            dsu.union(edges[forceEdge][0], edges[forceEdge][1]);
            weight += edges[forceEdge][2];
        }

        for (int i = 0; i < edges.length; i++) {
            if (i == skipEdge) continue; 

            if (dsu.union(edges[i][0], edges[i][1])) {
                weight += edges[i][2];
            }
        }

        return dsu.components == 1 ? weight : Integer.MAX_VALUE;
    }
}