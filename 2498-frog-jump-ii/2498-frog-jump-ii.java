class Solution {//Greedy Approach
    public int maxJump(int[] stones) {
        int maxDist = stones[1] - stones[0];
        
        for (int i = 2; i < stones.length; i++) {
            maxDist = Math.max(maxDist, stones[i] - stones[i - 2]);
        }
        
        return maxDist;
    }
}