
class Solution {

    public int shipWithinDays(int[] weights, int days) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum possible capacity
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        // Binary search on capacity
        while (low <= high) {

            int mid = low + (high - low) / 2;

            int requiredDays = daysRequired(weights, mid);

            if (requiredDays <= days) {
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Calculates days required for a given capacity
    public int daysRequired(int[] weights, int capacity) {

        int days = 1;
        int load = 0;

        for (int weight : weights) {

            if (load + weight > capacity) {
                days++;
                load = 0;
            }

            load += weight;
        }

        return days;
    }
}
