
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long limit = 100000L;

        Arrays.sort(nums);

        // Maximum product using the two largest absolute values
        long a = Math.abs((long) nums[0]);
        long b = Math.abs((long) nums[n - 1]);

        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long x = Math.abs((long) num);

            if (x >= max1) {
                max2 = max1;
                max1 = x;
            } else if (x > max2) {
                max2 = x;
            }
        }

        // Replace one element with +/- 100000
        long ans = limit * max1 * max2;

        // If n >= 4, we can choose three original elements
        if (n >= 4) {
            long p1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
            long p2 = (long) nums[0] * nums[1] * nums[n - 1];

            ans = Math.max(ans, Math.max(p1, p2));
        }

        return ans;
    }
}
