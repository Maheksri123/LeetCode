class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Already fed by a bucket placed at i - 1
                if (i > 0 && hamsters.charAt(i - 1) == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right (i + 1) to potentially feed i + 2 as well
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Advance past i + 1 so we don't re-evaluate it
                    i += 2;
                } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                    // Fallback: place bucket on the left (i - 1)
                    buckets++;
                } else {
                    // No adjacent empty slot available
                    return -1;
                }
            }
        }

        return buckets;
    }
}