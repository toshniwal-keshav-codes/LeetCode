class Solution {
    public int gcd(int a, int b) {
        if(b==0) return a;
        return gcd(b, a%b);
    }
    public long[] countSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;
        int q = queries.length;
        long[] ans = new long[q];
        int[][] events = new int[2 * q][4];
        int sz = 0;
        for (int i = 0; i < q; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            events[sz++] = new int[]{r, l, i, 1};
            if (l > 0) events[sz++] = new int[]{l - 1, l, i, -1};
        }
        Arrays.sort(events, 0, sz,(a, b) -> Integer.compare(a[0], b[0]));
        long[] b1 = new long[n + 2];
        long[] b2 = new long[n + 2];
        List<int[]> prev = new ArrayList<>();
        int ei = 0;
        for (int r = 0; r < n; r++) {
            int x = nums[r];
            List<int[]> curr = new ArrayList<>();
            curr.add(new int[]{r, r, x, x});
            for (int[] g : prev) {
                int newAnd = g[2] & x;
                int newGcd = gcd(g[3], x);
                int[] last = curr.get(curr.size() - 1);
                if (last[2] == newAnd && last[3] == newGcd) last[0] = g[0];

                else 
                    curr.add(new int[]{g[0], g[1], newAnd, newGcd});
            }
            for (int[] g : curr) {
                if (g[2] == g[3]) {
                    int l = g[0] + 1;
                    int rr = g[1] + 1;
                    for (int j = l; j <= n + 1; j += j & -j) 
                        b1[j]++;
                    for (int j = rr + 1; j <= n + 1; j += j & -j) {
                        b1[j]--;
                    }
                    for (int j = l; j <= n + 1; j += j & -j) {
                        b2[j] += l - 1;
                    }
                    for (int j = rr + 1; j <= n + 1; j += j & -j) {
                        b2[j] -= rr;
                    }
                }
            }
            while (ei < sz && events[ei][0] == r) {
                int L = events[ei][1] + 1;
                int idx = events[ei][2];
                int sign = events[ei][3];
                long s1 = 0, s2 = 0;
                for (int j = n; j > 0; j -= j & -j) {
                    s1 += b1[j];
                    s2 += b2[j];
                }
                long total = s1 * n - s2;
                s1 = 0;
                s2 = 0;
                for (int j = L - 1; j > 0; j -= j & -j) {
                    s1 += b1[j];
                    s2 += b2[j];
                }
                long before = s1 * (L - 1) - s2;
                ans[idx] += sign * (total - before);
                ei++;
            }
            prev = curr;
        }
        return ans;
    }
}
