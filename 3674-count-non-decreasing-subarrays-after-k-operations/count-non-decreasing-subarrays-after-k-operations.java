import java.util.*;

class Solution {

    public long countNonDecreasingSubarrays(int[] nums, int k) {

        int n = nums.length;

        long nD = 0;
        long diff = 0;

        int j = n - 1;

        Deque<int[]> dq = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {

            int max = nums[i];
            int count = 1;

            // Merge smaller elements
            while (!dq.isEmpty() && dq.peekLast()[0] < max) {

                int[] last = dq.pollLast();

                diff += (long)(max - last[0]) * last[1];

                count += last[1];
            }

            dq.offerLast(new int[]{max, count});

            // Shrink window if operations exceed k
            while (diff > k) {

                int[] first = dq.pollFirst();

                diff -= (long)(first[0] - nums[j]);

                j--;

                if (first[1] > 1) {
                    dq.offerFirst(
                        new int[]{first[0], first[1] - 1}
                    );
                }
            }

            // Count valid subarrays
            nD += j - i + 1;
        }

        return nD;
    }
}