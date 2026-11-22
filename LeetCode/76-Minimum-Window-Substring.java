class Solution {
    public String minWindow(String s, String t) {
        int n = s.length();
        int tn = t.length();
        if (n < tn) return "";

        int[][] pref = new int[n][128];
        pref[0][s.charAt(0)] = 1;

        for (int i = 1; i < n; i++) {
            for (int c = 0; c < 128; c++) {
                pref[i][c] = pref[i - 1][c];
            }
            pref[i][s.charAt(i)]++;
        }

        int[] tFreq = new int[128];
        for (int i = 0; i < tn; i++) {
            tFreq[t.charAt(i)]++;
        }

        int low = tn, high = n;
        int bestStart = -1, bestLen = Integer.MAX_VALUE;

        while (low <= high) {
            int len = low + (high - low) / 2;
            int foundStart = -1;

            for (int i = len - 1; i < n; i++) {
                boolean allSatisfied = true;
                for (int c = 0; c < 128; c++) {
                    if (tFreq[c] > 0 && getFreq(pref, i - len + 1, i, c) < tFreq[c]) {
                        allSatisfied = false;
                        break;
                    }
                }
                if (allSatisfied) {
                    foundStart = i - len + 1;
                    break;
                }
            }

            if (foundStart != -1) {
                bestStart = foundStart;
                bestLen = len;
                high = len - 1;
            } else {
                low = len + 1;
            }
        }

        return bestStart == -1 ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    private int getFreq(int[][] pref, int l, int r, int c) {
        if (l == 0) {
            return pref[r][c];
        }
        return pref[r][c] - pref[l - 1][c];
    }
}