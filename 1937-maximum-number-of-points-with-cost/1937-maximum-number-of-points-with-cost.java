class Solution {
    public long maxPoints(int[][] points) {
        int m = points.length;
        int n = points[0].length;
        long[] prev = new long[n];

        for (int col = 0; col < n; col++) {
            prev[col] = points[0][col];
        }

        for (int row = 1; row < m; row++) {
            long[] leftMax = new long[n];
            long[] rightMax = new long[n];
            long[] curr = new long[n];

            leftMax[0] = prev[0];
            for (int col = 1; col < n; col++) {
                leftMax[col] = Math.max(leftMax[col - 1] - 1, prev[col]);
            }

            rightMax[n - 1] = prev[n - 1];
            for (int col = n - 2; col >= 0; col--) {
                rightMax[col] = Math.max(rightMax[col + 1] - 1, prev[col]);
            }

            for (int col = 0; col < n; col++) {
                curr[col] = points[row][col] + Math.max(leftMax[col], rightMax[col]);
            }

            prev = curr;
        }

        long maxScore = 0;
        for (long val : prev) {
            maxScore = Math.max(maxScore, val);
        }
        return maxScore;
    }
}