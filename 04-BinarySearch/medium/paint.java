
class Solution {
    public int paint(int A, int B, int[] C) {

        long low = 0;
        long high = 0;

        for (int num : C) {
            low = Math.max(low, num);
            high += num;
        }

        while (low <= high) {

            long mid = low + (high - low) / 2;

            int reqpainter = required(C, mid);

            if (reqpainter <= A) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        long MOD = 10000003L;

        return (int)((low * B) % MOD);
    }

    public int required(int[] C, long capacity) {

        int painter = 1;
        long load = 0;

        for (int num : C) {

            if (load + num > capacity) {
                painter++;
                load = 0;
            }

            load += num;
        }

        return painter;
    }
}
