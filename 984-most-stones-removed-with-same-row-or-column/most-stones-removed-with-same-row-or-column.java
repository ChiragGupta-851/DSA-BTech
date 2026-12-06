class Solution {
    static class DisjointSet {
        Map<Integer, Integer> parent = new HashMap<>();
        Map<Integer, Integer> size = new HashMap<>();

        public int find(int node) {
            if (!parent.containsKey(node)) {
                parent.put(node, node);
                size.put(node, 1);
                return node;
            }
            if (parent.get(node) == node) {
                return node;
            }
            // Path compression
            int root = find(parent.get(node));
            parent.put(node, root);
            return root;
        }

        public void union(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);
            if (rootU == rootV) return;

            // Union by size
            if (size.get(rootU) < size.get(rootV)) {
                parent.put(rootU, rootV);
                size.put(rootV, size.get(rootV) + size.get(rootU));
            } else {
                parent.put(rootV, rootU);
                size.put(rootU, size.get(rootU) + size.get(rootV));
            }
        }
    }
    public int removeStones(int[][] stones) {
        DisjointSet dsu = new DisjointSet();
        Set<Integer> activeNodes = new HashSet<>();

        for (int[] stone : stones) {
            int rowNode = stone[0];
            int colNode = ~stone[1]; 

            dsu.union(rowNode, colNode);
            activeNodes.add(rowNode);
            activeNodes.add(colNode);
        }

        int components = 0;
        for (int node : activeNodes) {
            if (dsu.find(node) == node) {
                components++;
            }
        }

        return stones.length - components;
    }
}