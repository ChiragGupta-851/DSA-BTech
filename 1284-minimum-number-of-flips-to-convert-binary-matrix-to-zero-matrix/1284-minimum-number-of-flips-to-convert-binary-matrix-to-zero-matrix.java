class Solution {
    public int minFlips(int[][] mat) {//BFS Bitmask 
        int m = mat.length;
        int n = mat[0].length;
        int totalCells = m * n;

        // 1. Pack initial grid into a bitmask
        int startMask = 0;
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (mat[r][c] == 1) {
                    startMask |= (1 << (r * n + c));
                }
            }
        }
        if (startMask == 0) return 0;

        // 2. Precompute XOR masks for clicking each cell (r, c)
        int[] flipMasks = new int[totalCells];
        int[][] dirs = {{0, 0}, {1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int mask = 0;
                for (int[] d : dirs) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        mask |= (1 << (nr * n + nc));
                    }
                }
                flipMasks[r * n + c] = mask;
            }
        }

        // 3. Standard shortest-path BFS toward state 0
        Queue<Integer> queue = new ArrayDeque<>();
        boolean[] visited = new boolean[1 << totalCells];
        queue.offer(startMask);
        visited[startMask] = true;

        int steps = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            steps++;
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                for (int flip : flipMasks) {
                    int next = curr ^ flip;
                    if (next == 0) return steps;
                    if (!visited[next]) {
                        visited[next] = true;
                        queue.offer(next);
                    }
                }
            }
        }
        return -1;

    }
}