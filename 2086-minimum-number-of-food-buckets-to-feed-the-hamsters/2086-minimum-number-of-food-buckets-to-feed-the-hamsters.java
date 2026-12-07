class Solution {
    public int minimumBuckets(String hamsters) {
        char[] h = hamsters.toCharArray();
        int n = h.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (h[i] != 'H') continue;

            // Already fed by a bucket on the left
            if (i > 0 && h[i - 1] == 'B') continue;

            // Prefer placing on the right
            if (i + 1 < n && h[i + 1] == '.') {
                h[i + 1] = 'B';
                count++;
            }
            // Otherwise place on the left
            else if (i > 0 && h[i - 1] == '.') {
                h[i - 1] = 'B';
                count++;
            }
            // No spot available
            else {
                return -1;
            }
        }
        return count;
    }
}