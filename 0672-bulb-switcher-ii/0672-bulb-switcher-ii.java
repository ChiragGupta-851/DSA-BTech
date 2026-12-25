class Solution {
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;

        n = Math.min(n, 6);
        int startMask = (1 << n) - 1;

        int[] buttons = new int[4];
        buttons[0] = startMask; 
        
        for (int i = 0; i < n; i++) {
            int bulbNum = i + 1; // 1-indexed bulb position
            if (bulbNum % 2 == 0) buttons[1] |= (1 << i); // Button 2: even bulbs
            if (bulbNum % 2 == 1) buttons[2] |= (1 << i); // Button 3: odd bulbs
            if (bulbNum % 3 == 1) buttons[3] |= (1 << i); // Button 4: 3k + 1 bulbs
        }

        // Standard level-by-level BFS
        Set<Integer> currentLevel = new HashSet<>();
        currentLevel.add(startMask);

        // Any press count > 3 reaches the exact same set of states as 2 or 3 presses
        int steps = Math.min(presses, 3);

        for (int step = 0; step < steps; step++) {
            Set<Integer> nextLevel = new HashSet<>();
            for (int state : currentLevel) {
                for (int btnMask : buttons) {
                    nextLevel.add(state ^ btnMask); // XOR toggles the bits
                }
            }
            currentLevel = nextLevel;
        }

        return currentLevel.size();
    }
}