class Solution {

    static int n;
    static long[] segTree;
    static long[] lazy;

    // Range update: mark positions as illuminated
    static void lazyUpdate(int idx, int l, int r,
                           int ql, int qr) {

        if (lazy[idx] == 1) {
            segTree[idx] = r - l + 1;

            if (l != r) {
                lazy[2 * idx + 1] = 1;
                lazy[2 * idx + 2] = 1;
            }

            lazy[idx] = 0;
        }

        if (ql > r || qr < l) return;

        if (ql <= l && r <= qr) {

            segTree[idx] = r - l + 1;

            if (l != r) {
                lazy[2 * idx + 1] = 1;
                lazy[2 * idx + 2] = 1;
            }

            return;
        }

        int m = l + (r - l) / 2;

        lazyUpdate(2 * idx + 1, l, m, ql, qr);
        lazyUpdate(2 * idx + 2, m + 1, r, ql, qr);

        segTree[idx] = segTree[2 * idx + 1]
                     + segTree[2 * idx + 2];
    }

    // Find leftmost uncovered position
    static int findFirst(int idx, int l, int r) {

        if (segTree[idx] == r - l + 1) {
            return -1;
        }

        if (l == r) return l;

        if (lazy[idx] == 1) {
            segTree[idx] = r - l + 1;

            lazy[2 * idx + 1] = 1;
            lazy[2 * idx + 2] = 1;

            lazy[idx] = 0;
        }

        int m = l + (r - l) / 2;

        int left = findFirst(2 * idx + 1, l, m);

        if (left != -1) return left;

        return findFirst(2 * idx + 2, m + 1, r);
    }

    public int minLights(int[] lights) {

        n = lights.length;

        segTree = new long[4 * n];
        lazy = new long[4 * n];

        // Existing bulbs
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                lazyUpdate(0, 0, n - 1, left, right);
            }
        }

        int ans = 0;

        while (true) {

            int pos = findFirst(0, 0, n - 1);

            if (pos == -1) break;

            int bulb = Math.min(pos + 1, n - 1);

            int left = Math.max(0, bulb - 1);
            int right = Math.min(n - 1, bulb + 1);

            lazyUpdate(0, 0, n - 1, left, right);

            ans++;
        }

        return ans;
    }
}
