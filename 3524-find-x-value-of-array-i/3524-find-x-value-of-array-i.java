class Solution {
    public long[] resultArray(int[] nums, int k) {

        long[] ans = new long[k];

        // dp[r] = number of subarrays ending at the
        // previous index whose product % k == r
        long[] dp = new long[k];

        for (int num : nums) {

            int mod = num % k;

            // Subarrays ending at current index
            long[] next = new long[k];

            // Start a new subarray with nums[i]
            next[mod] = 1;

            // Extend all previous subarrays
            for (int r = 0; r < k; r++) {
                int newRemainder = (int) ((long) r * mod % k);

                next[newRemainder] += dp[r];
            }

            // Add current subarrays to the final answer
            for (int r = 0; r < k; r++) {
                ans[r] += next[r];
            }

            dp = next;
        }

        return ans;
    }
}
