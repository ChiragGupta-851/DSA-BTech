class Solution {
    public int numDecodings(String s) { //DP Problem
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        int n = s.length();
        int prev2 = 1;
        int prev1 = 1;
        for (int i = 2; i <= n; i++) {
            int curr = 0;
            char oneDigit = s.charAt(i - 1);
            char twoDigitFirst = s.charAt(i - 2);

            if (oneDigit != '0') {
                curr += prev1;
            }
            if (twoDigitFirst == '1' || (twoDigitFirst == '2' && oneDigit <= '6')) {
                curr += prev2;
            }

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}