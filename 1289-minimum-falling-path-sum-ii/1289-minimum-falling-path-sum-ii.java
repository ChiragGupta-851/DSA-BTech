class Solution {
    public int minFallingPathSum(int[][] grid) { //DP Problem
        int n = grid.length;
        int[] prev = new int[n];   
         for (int col = 0; col < n; col++) {
            prev[col] = grid[0][col];
        }

        for (int row = 1; row < n; row++) {
            int[] curr = new int[n];
            for (int col = 0; col < n; col++) {
                int minPrev = Integer.MAX_VALUE;
                
                for (int prevCol = 0; prevCol < n; prevCol++) {
                    if (prevCol != col) {
                        minPrev = Math.min(minPrev, prev[prevCol]);
                    }
                }
                curr[col] = grid[row][col] + minPrev;
            }
            prev = curr;
        }
        int ans = Integer.MAX_VALUE;
        for (int val : prev) {
            ans = Math.min(ans, val);
        }
        return ans;
    }
}