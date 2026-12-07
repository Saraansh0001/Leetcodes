class Solution {
    public int minimumBuckets(String hamsters) {

        int count = 0;
        int n = hamsters.length();

        for (int i = 0; i < n; i++) {

            if (hamsters.charAt(i) == 'H') {

                // Already fed by the left bucket
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }

                // Place bucket on the right if possible
                if (i < n - 1 && hamsters.charAt(i + 1) == '.') {
                    hamsters = hamsters.substring(0, i + 1) + "B" + hamsters.substring(i + 2);
                    count++;
                }

                // Otherwise, place bucket on the left
                else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    hamsters = hamsters.substring(0, i - 1) + "B" + hamsters.substring(i);
                    count++;
                }

                // No available position
                else {
                    return -1;
                }
            }
        }

        return count;
    }
}