class Solution {
    public int minimumRecolors(String blocks, int k) {
        int cntWhite = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                cntWhite++;
            }
        }

        int mini = cntWhite;
        for (int i = k; i < blocks.length(); i++) {
            if (blocks.charAt(i - k) == 'W') {
                cntWhite--;
            }
            if (blocks.charAt(i) == 'W') {
                cntWhite++;
            }
            mini = Integer.min(mini, cntWhite);
        }

        return mini;
    }
}
