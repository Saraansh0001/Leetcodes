class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int[] diffL = new int[n];
        int[] diffR = new int[n];

        left[0] = 1;

        // Longest arithmetic subarray ending at i
        for (int i = 1; i < n; i++) {
            diffL[i] = nums[i] - nums[i - 1];

            if (i >= 2 && diffL[i] == diffL[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;

        // Longest arithmetic subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            diffR[i] = nums[i + 1] - nums[i];

            if (i + 2 < n && diffR[i] == diffR[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // No replacement
            ans = Math.max(ans, left[i]);

            // Replace current element and extend left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace current element and extend right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Replace current element and connect both sides
            if (i > 0 && i < n - 1) {

                int sum = nums[i - 1] + nums[i + 1];

                if (sum % 2 == 0) {

                    int d = sum / 2 - nums[i - 1];

                    int l = 1;
                    int r = 1;

                    if (i >= 2 && diffL[i - 1] == d) {
                        l = left[i - 1];
                    }

                    if (i + 2 < n && diffR[i + 1] == d) {
                        r = right[i + 1];
                    }

                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }

        return ans;
    }
}
