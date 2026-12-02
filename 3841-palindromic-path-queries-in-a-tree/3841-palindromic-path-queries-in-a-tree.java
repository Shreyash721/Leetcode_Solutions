
import java.util.*;

class Solution {
    int n, timer;
    int[][] up;
    int[] tin, tout, dep, val, bit;
    List<Integer>[] adj;

    void dfs() {
        int[] par = new int[n];
        Arrays.fill(par,-1);

        int[] st = new int[n];
        int[] idx = new int[n];
        int top = 0;

        st[top++] = 0;
        par[0] = 0;
        tin[0] = ++timer;

        while(top > 0) {
            int u = st[top-1];

            if(idx[u] < adj[u].size()) {
                int v = adj[u].get(idx[u]++);

                if(v == par[u]) continue;

                par[v] = u;
                dep[v] = dep[u] + 1;
                tin[v] = ++timer;
                st[top++] = v;
            } else {
                tout[u] = timer;
                top--;
            }
        }

        for(int i = 0; i < n; i++) {
            up[0][i] = par[i];
        }

        for(int j = 1; j < up.length; j++) {
            for(int i = 0; i < n; i++) {
                up[j][i] = up[j-1][up[j-1][i]];
            }
        }
    }

    void update(int i, int x) {
        while(i <= n) {
            bit[i] ^= x;
            i += i & -i;
        }
    }

    int get(int i) {
        int res = 0;
        while(i > 0) {
            res ^= bit[i];
            i -= i & -i;
        }
        return res;
    }

    int lca(int u, int v) {
        if(dep[u] < dep[v]) {
            int t = u;
            u = v;
            v = t;
        }

        int d = dep[u] - dep[v];

        for(int j = 0; j < up.length; j++) {
            if((d & (1 << j)) != 0) {
                u = up[j][u];
            }
        }

        if(u == v) return u;

        for(int j = up.length-1; j >= 0; j--) {
            if(up[j][u] != up[j][v]) {
                u = up[j][u];
                v = up[j][v];
            }
        }

        return up[0][u];
    }

    public List<Boolean> palindromePath(int n, int[][] edges, String s, String[] queries) {
        this.n = n;
        adj = new ArrayList[n];

        for(int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        for(int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }

        int m = 1;
        while((1 << m) <= n) m++;

        up = new int[m][n];
        tin = new int[n];
        tout = new int[n];
        dep = new int[n];
        val = new int[n];
        bit = new int[n+1];

        for(int i = 0; i < n; i++) {
            val[i] = 1 << (s.charAt(i)-'a');
        }

        dfs();

        for(int i = 0; i < n; i++) {
            update(tin[i],val[i]);
            update(tout[i]+1,val[i]);
        }

        List<Boolean> res = new ArrayList<>();

        for(String q : queries) {
            String[] a = q.split(" ");
            int u = Integer.parseInt(a[1]);

            if(a[0].equals("update")) {
                int nv = 1 << (a[2].charAt(0)-'a');
                int diff = val[u] ^ nv;

                update(tin[u],diff);
                update(tout[u]+1,diff);

                val[u] = nv;
            } else {
                int v = Integer.parseInt(a[2]);
                int l = lca(u,v);

                int mask = get(tin[u]) ^ get(tin[v]) ^ val[l];

                res.add(Integer.bitCount(mask) <= 1);
            }
        }

        return res;
    }
}
