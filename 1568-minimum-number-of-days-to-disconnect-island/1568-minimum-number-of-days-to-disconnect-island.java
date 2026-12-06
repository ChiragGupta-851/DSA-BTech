class Solution {// Articulation Point
    private int timer = 0;
    private boolean hasArticulationPoint = false;
    private final int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    public int minDays(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int totalCells = rows * cols;

        int[] disc = new int[totalCells];
        int[] low = new int[totalCells];
        Arrays.fill(disc, -1);

        int landCount = 0;
        int islandCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    landCount++;
                    int id = r * cols + c;
                    if (disc[id] == -1) {
                        islandCount++;
                        // Already disconnected (more than 1 island)
                        if (islandCount > 1) return 0;
                        
                        dfs(r, c, -1, grid, disc, low);
                    }
                }
            }
        }

        // Edge cases: 0 land cells (already disconnected) or 1 land cell (1 day to remove)
        if (landCount == 0) return 0;
        if (landCount == 1) return 1;

        // If an articulation point exists, removing it disconnects the island in 1 day
        if (hasArticulationPoint) return 1;

        // Otherwise, we can always isolate a corner cell in 2 days
        return 2;
    }

    private void dfs(int r, int c, int parentId, int[][] grid, int[] disc, int[] low) {
        int rows = grid.length;
        int cols = grid[0].length;
        int u = r * cols + c;

        disc[u] = low[u] = timer++;
        int children = 0;

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols || grid[nr][nc] == 0) {
                continue;
            }

            int v = nr * cols + nc;
            if (v == parentId) {
                continue;
            }

            if (disc[v] == -1) {
                children++;
                dfs(nr, nc, u, grid, disc, low);
                low[u] = Math.min(low[u], low[v]);

                // Case 1: Non-root articulation point
                if (parentId != -1 && low[v] >= disc[u]) {
                    hasArticulationPoint = true;
                }
            } else {
                // Back-edge
                low[u] = Math.min(low[u], disc[v]);
            }
        }

        // Case 2: Root articulation point
        if (parentId == -1 && children > 1) {
            hasArticulationPoint = true;
        }
    }
}