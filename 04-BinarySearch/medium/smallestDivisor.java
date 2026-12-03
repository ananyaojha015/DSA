
class Solution {
    public int smallestDivisor(int[] nums, int limit) {

        int low = 1;
        int high = 0;

        // Find maximum element
        for (int num : nums) {
            high = Math.max(high, num);
        }

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int sum = 0;

            // Calculate sum of ceiling divisions
            for (int i = 0; i < nums.length; i++) {

                sum += nums[i] / mid;

                if (nums[i] % mid != 0) {
                    sum++;
                }
            }

            if (sum <= limit) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }
}
