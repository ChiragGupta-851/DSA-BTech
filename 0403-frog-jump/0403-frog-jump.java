class Solution {// DP Problem
    public boolean canCross(int[] stones) {
         if (stones[1] != 1) {
            return false; 
        }
        Map<Integer, Set<Integer>> dp = new HashMap<>();
        for (int stone : stones) {
            dp.put(stone, new HashSet<>());
        }
        dp.get(0).add(0);
        for (int stone : stones) {
            for (int k : dp.get(stone)) {
                for (int nextJump = k - 1; nextJump <= k + 1; nextJump++) {
                    if (nextJump > 0 && dp.containsKey(stone + nextJump)) {
                        dp.get(stone + nextJump).add(nextJump);
                    }
                }
            }
        }

        return !dp.get(stones[stones.length - 1]).isEmpty();
    }
}