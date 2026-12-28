class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }
        boolean[] stat = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            stat[i] = active > 0;
        }
        int count = 0;
        int coveredUntil = -1;
        for (int i = 0; i < n; i++) {
            if (!stat[i] && i > coveredUntil) {
                int pos = Math.min(n - 1, i + 1);
                coveredUntil = Math.min(n - 1, pos + 1);
                count++;
            }
        }
        return count;
    }
}