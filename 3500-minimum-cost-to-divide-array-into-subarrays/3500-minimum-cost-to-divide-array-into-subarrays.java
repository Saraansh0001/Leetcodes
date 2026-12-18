
class Solution {

    class Line {
        long m, b;

        Line(long m, long b) {
            this.m = m;
            this.b = b;
        }

        long get(long x) {
            return m * x + b;
        }
    }

    class LiChao {

        long[] x;
        Line[] tree;
        int n;

        LiChao(long[] x) {
            this.x = x;
            this.n = x.length;
            tree = new Line[4 * n];
        }

        void add(Line line) {
            insert(1, 0, n - 1, line);
        }

        void insert(int node, int l, int r, Line line) {

            if (tree[node] == null) {
                tree[node] = line;
                return;
            }

            int mid = (l + r) / 2;

            Line cur = tree[node];

            if (line.get(x[mid]) < cur.get(x[mid])) {
                tree[node] = line;
                line = cur;
                cur = tree[node];
            }

            if (l == r) return;

            if (line.get(x[l]) < cur.get(x[l])) {
                insert(node * 2, l, mid, line);
            }
            else if (line.get(x[r]) < cur.get(x[r])) {
                insert(node * 2 + 1, mid + 1, r, line);
            }
        }

        long query(int idx) {
            return query(1, 0, n - 1, idx);
        }

        long query(int node, int l, int r, int idx) {

            long ans = Long.MAX_VALUE / 4;

            if (tree[node] != null) {
                ans = tree[node].get(x[idx]);
            }

            if (l == r) return ans;

            int mid = (l + r) / 2;

            if (idx <= mid) {
                ans = Math.min(ans,
                    query(node * 2, l, mid, idx));
            }
            else {
                ans = Math.min(ans,
                    query(node * 2 + 1, mid + 1, r, idx));
            }

            return ans;
        }
    }

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] preNum = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNum[i + 1] = preNum[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long INF = Long.MAX_VALUE / 4;

        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int t = 1; t <= n; t++) {

            Arrays.fill(curr, INF);

            long[] x = new long[n + 1];

            for (int j = 0; j <= n; j++) {
                x[j] = preNum[j] + (long) k * t;
            }

            LiChao cht = new LiChao(x);

            for (int j = t; j <= n; j++) {

                int l = j - 1;

                if (prev[l] != INF) {

                    Line line = new Line(
                        -preCost[l],
                        prev[l]
                    );

                    cht.add(line);
                }

                long best = cht.query(j);

                curr[j] =
                    (preNum[j] + (long) k * t) * preCost[j]
                    + best;
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
