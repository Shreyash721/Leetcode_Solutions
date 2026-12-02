
class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
        int n = nums.length;
        int[] nxt = new int[n];
        int[] st = new int[n];
        int top = -1;

        for(int i = n - 1; i >= 0; i--) {
            while(top >= 0 && nums[st[top]] <= nums[i]) top--;
            nxt[i] = top == -1 ? n : st[top];
            st[++top] = i;
        }

        long[] pref = new long[n + 1];
        for(int i = 0; i < n; i++) {
            pref[i + 1] = pref[i] + nums[i];
        }

        int m = 17;
        int[][] up = new int[m][n];
        long[][] sum = new long[m][n];

        for(int i = 0; i < n; i++) {
            up[0][i] = nxt[i];
            sum[0][i] = (long) nums[i] * (nxt[i] - i) - (pref[nxt[i]] - pref[i]);
        }

        for(int j = 1; j < m; j++) {
            for(int i = 0; i < n; i++) {
                int mid = up[j - 1][i];
                if(mid < n) {
                    up[j][i] = up[j - 1][mid];
                    sum[j][i] = sum[j - 1][i] + sum[j - 1][mid];
                } else {
                    up[j][i] = n;
                    sum[j][i] = sum[j - 1][i];
                }
            }
        }

        long ans = 0;

        for(int l = 0; l < n; l++) {
            int lo = l, hi = n - 1, best = l - 1;

            while(lo <= hi) {
                int r = lo + (hi - lo) / 2;
                int cur = l;
                long cost = 0;

                for(int j = m - 1; j >= 0; j--) {
                    if(up[j][cur] <= r) {
                        cost += sum[j][cur];
                        cur = up[j][cur];
                    }
                }

                cost += (long) nums[cur] * (r - cur + 1)
                      - (pref[r + 1] - pref[cur]);

                if(cost <= k) {
                    best = r;
                    lo = r + 1;
                } else {
                    hi = r - 1;
                }
            }

            ans += best - l + 1;
        }

        return ans;
    }
}
