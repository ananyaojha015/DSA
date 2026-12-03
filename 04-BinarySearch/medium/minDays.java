
class Solution {

    public int minDays(int[] nums, int m, int k) {

        int n = nums.length;

        // Check if making m bouquets is possible
        if ((long) m * k > n) {
            return -1;
        }

        // Find minimum and maximum blooming days
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int num : nums) {
            low = Math.min(low, num);
            high = Math.max(high, num);
        }

        // Binary Search on Answers
        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canMake(nums, m, k, mid)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private boolean canMake(int[] nums, int m, int k, int day) {

        int bouquets = 0;
        int consecutive = 0;

        for (int num : nums) {

            if (num <= day) {
                consecutive++;

                if (consecutive == k) {
                    bouquets++;
                    consecutive = 0;
                }

            } else {
                consecutive = 0;
            }

            if (bouquets >= m) {
                return true;
            }
        }

        return false;
    }
}
