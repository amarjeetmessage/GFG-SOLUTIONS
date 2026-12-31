class Solution {
    public int kokoEat(int[] arr, int k) {
        int start = 1;
        int end = 0;

        for (int pile : arr) {
            end = Math.max(end, pile);
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            long hours = findTime(arr, mid, k);

            if (hours <= k) {
                end = mid - 1;    // This speed works. Try a slower one.
            } else {
                start = mid + 1;  // Too slow. Try a faster one.
            }
        }

        return start;
    }

    private long findTime(int[] arr, int speed, int k) {
        long hours = 0;

        for (int pile : arr) {
            hours += (pile + speed - 1L) / speed;

            if (hours > k) {
                break;  // Already too slow.
            }
        }

        return hours;
    }
}