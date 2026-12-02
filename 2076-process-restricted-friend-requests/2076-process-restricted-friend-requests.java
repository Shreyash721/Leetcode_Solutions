
class Solution {
    int[] par;

    int find(int x) {
        if(par[x] != x) par[x] = find(par[x]);
        return par[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        par = new int[n];
        for(int i = 0; i < n; i++) par[i] = i;

        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if(u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for(int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);

                if((u == x && v == y) || (u == y && v == x)) {
                    valid = false;
                    break;
                }
            }

            if(valid) {
                par[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }
}
