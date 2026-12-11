
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] prefix = new int[m + 1];
        int[] suffix = new int[m + 1];

        prefix[0] = 0;

        int i = 0;

        for (int j = 0; j < m; j++) {
            if (i < n && s.charAt(i) == t.charAt(j)) {
                i++;
            }
            prefix[j + 1] = i;
        }

        suffix[m] = 0;
        i = n - 1;

        for (int j = m - 1; j >= 0; j--) {
            if (i >= 0 && s.charAt(i) == t.charAt(j)) {
                i--;
            }
            suffix[j] = n - 1 - i;
        }

        for (int j = 0; j < m; j++) {
            if (prefix[j] + suffix[j + 1] >= n - 1) {
                return true;
            }
        }

        return false;
    }
}
