class Solution {
    public int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
    public long countSubarrays(int[] nums) {
        long ans = 0;
        Map<Long, Long> prev = new HashMap<>();
        for (int x : nums) {
            Map<Long, Long> curr = new HashMap<>();
            long key = ((long)x << 32) | (x & 0xffffffffL);
            curr.put(key, 1L);
            for (long k : prev.keySet()) {
                int g = (int)(k >> 32);
                int b = (int)k;
                int newGcd = gcd(g, x);
                int newBit = b & x;
                long newKey =((long)newGcd << 32) |(newBit & 0xffffffffL);
                curr.put(newKey,curr.getOrDefault(newKey, 0L)+ prev.get(k));
            }
            for (long k : curr.keySet()) {
                int g = (int)(k >> 32);
                int b = (int)k;
                if (g == b) ans += curr.get(k);
            }
            prev = curr;
        }
        return ans;
    }
}