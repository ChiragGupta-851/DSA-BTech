class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        if (m == 0) return true;
        if (m > n) return false;
        
        int[] pref = new int[m];
        Arrays.fill(pref, Integer.MAX_VALUE);
        int j = 0;
        for (int i = 0; i < m && j < n; j++) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i] = j;
                i++;
            }
        }
        
        if (pref[m - 1] != Integer.MAX_VALUE) {
            return true;
        }
        
        int[] suff = new int[m];
        Arrays.fill(suff, Integer.MIN_VALUE);
        j = n - 1;
        for (int i = m - 1; i >= 0 && j >= 0; j--) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;
            }
        }
        
        for (int i = 0; i < m; i++) {
            int left = (i == 0) ? -1 : pref[i - 1];
            int right = (i == m - 1) ? n : suff[i + 1];
            
            if (left != Integer.MAX_VALUE && right != Integer.MIN_VALUE && right - left > 1) {
                return true;
            }
        }
        
        return false;
    }
}