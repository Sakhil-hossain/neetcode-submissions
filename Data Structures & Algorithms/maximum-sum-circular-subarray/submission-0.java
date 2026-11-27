class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int currentMax = 0;
        int maxSum = Integer.MIN_VALUE;

        int currentMin = 0;
        int minSum = Integer.MAX_VALUE;

        int totalSum = 0;

        for (int num : nums) {

            // Maximum subarray
            currentMax += num;
            maxSum = Math.max(maxSum, currentMax);

            if (currentMax < 0) {
                currentMax = 0;
            }

            // Minimum subarray
            currentMin += num;
            minSum = Math.min(minSum, currentMin);

            if (currentMin > 0) {
                currentMin = 0;
            }

            // Total sum
            totalSum += num;
        }

        // All elements are negative
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
        
    }
}