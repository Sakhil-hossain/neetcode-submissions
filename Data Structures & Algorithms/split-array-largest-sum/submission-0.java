
class Solution {

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        // Find minimum and maximum search boundaries
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        // Binary search on answer
        while (low < high) {

            int mid = low + (high - low) / 2;

            int count = countSubarrays(nums, mid);

            if (count <= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    // Count required subarrays
    public int countSubarrays(int[] nums, int maxSum) {

        int count = 1;
        int sum = 0;

        for (int num : nums) {

            if (sum + num <= maxSum) {
                sum += num;
            } else {
                count++;
                sum = num;
            }
        }

        return count;
    }
}
