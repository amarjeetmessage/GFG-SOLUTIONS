class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long d = (long) r - l;

        if (n < 3 || n > 2 * d + 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        // Leave as much room as possible on the right
        int down = (int) Math.min(d, n - 2);
        int peak = n - 1 - down;
        ans[peak] = r;

        // Fill the left side, moving backwards
        int i = peak - 1;
        while (i >= 0) {
            ans[i] = ans[i + 1] - 1;
            i--;
        }

        // Fill the right side, moving forwards
        i = peak + 1;
        while (i < n) {
            ans[i] = ans[i - 1] - 1;
            i++;
        }

        return ans;
    }
}