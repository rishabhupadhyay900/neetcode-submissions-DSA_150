class Solution {

    public int expand(String s, int l, int r) {

        if (l < 0 || r >= s.length()) {
            return 0;
        }

        if (s.charAt(l) != s.charAt(r)) {
            return 0;
        }

        return 1 + expand(s, l - 1, r + 1);
    }

    public int rec(String s, int i) {

        if (i == s.length()) {
            return 0;
        }

        // Odd length palindromes
        int odd = expand(s, i, i);

        // Even length palindromes
        int even = expand(s, i, i + 1);

        return odd + even + rec(s, i + 1);
    }

    public int countSubstrings(String s) {

        return rec(s, 0);
    }
}