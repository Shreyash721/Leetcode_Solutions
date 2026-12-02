
import java.util.*;

class Solution {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[][] a = new int[n][2];

        for(int i = 0; i < n; i++) {
            a[i][0] = nums[i];
            a[i][1] = i;
        }

        Arrays.sort(a,(x,y) -> Integer.compare(x[0],y[0]));

        int[] pos = new int[n];
        int[] nxt = new int[n];
        int[] comp = new int[n];

        for(int i = 0; i < n; i++) {
            pos[a[i][1]] = i;
        }

        int r = 0;
        for(int i = 0; i < n; i++) {
            r = Math.max(r,i);

            while(r+1 < n && (long)a[r+1][0]-a[i][0] <= maxDiff) {
                r++;
            }

            nxt[i] = r;
        }

        int c = 0;
        comp[0] = 0;

        for(int i = 1; i < n; i++) {
            if((long)a[i][0]-a[i-1][0] > maxDiff) c++;
            comp[i] = c;
        }

        int m = 17;
        int[][] up = new int[m][n];

        for(int i = 0; i < n; i++) up[0][i] = nxt[i];

        for(int j = 1; j < m; j++) {
            for(int i = 0; i < n; i++) {
                up[j][i] = up[j-1][up[j-1][i]];
            }
        }

        int[] ans = new int[queries.length];

        for(int i = 0; i < queries.length; i++) {
            int u = pos[queries[i][0]];
            int v = pos[queries[i][1]];

            if(comp[u] != comp[v]) {
                ans[i] = -1;
                continue;
            }

            if(u > v) {
                int t = u;
                u = v;
                v = t;
            }

            int steps = 0;

            for(int j = m-1; j >= 0; j--) {
                if(up[j][u] < v) {
                    u = up[j][u];
                    steps += 1 << j;
                }
            }

            if(u < v) steps++;

            ans[i] = steps;
        }

        return ans;
    }
}
