
import java.util.Arrays;

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        Arrays.fill(prefix, -1);
        Arrays.fill(suffix, -1);

        // Step 1: Earliest matching positions
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j == m) break;

            prefix[i] = j;
            j++;
        }

        // Already a subsequence?
        if (prefix[n - 1] != -1) {
            return true;
        }

        // Step 2: Latest matching positions
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j < 0) break;

            suffix[i] = j;
            j--;
        }

        // Step 3: Try replacing each character

        // Replace first character
        if (n == 1 || suffix[1] > 0) {
            return true;
        }

        // Replace last character
        if (prefix[n - 2] != -1 &&
            prefix[n - 2] < m - 1) {
            return true;
        }

        // Replace a middle character
        for (int i = 1; i < n - 1; i++) {
            if (prefix[i - 1] != -1 &&
                suffix[i + 1] != -1 &&
                prefix[i - 1] + 1 < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
//recursion + Memo was i builted but this prefix ans suffix one pasted..

