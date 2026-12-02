
import java.util.*;

class Solution {
    class Median {
        TreeMap<Long,Integer> low = new TreeMap<>();
        TreeMap<Long,Integer> high = new TreeMap<>();
        int ls = 0, hs = 0;
        long sumL = 0, sumH = 0;

        void add(TreeMap<Long,Integer> map, long x) {
            map.put(x,map.getOrDefault(x,0)+1);
        }

        void remove(TreeMap<Long,Integer> map, long x) {
            int c = map.get(x);
            if(c == 1) map.remove(x);
            else map.put(x,c-1);
        }

        void balance() {
            int target = (ls + hs + 1) / 2;

            while(ls > target) {
                long x = low.lastKey();
                remove(low,x);
                add(high,x);
                ls--;
                hs++;
                sumL -= x;
                sumH += x;
            }

            while(ls < target) {
                long x = high.firstKey();
                remove(high,x);
                add(low,x);
                hs--;
                ls++;
                sumH -= x;
                sumL += x;
            }
        }

        void insert(long x) {
            if(low.isEmpty() || x <= low.lastKey()) {
                add(low,x);
                ls++;
                sumL += x;
            } else {
                add(high,x);
                hs++;
                sumH += x;
            }
            balance();
        }

        void erase(long x) {
            if(low.containsKey(x)) {
                remove(low,x);
                ls--;
                sumL -= x;
            } else {
                remove(high,x);
                hs--;
                sumH -= x;
            }
            balance();
        }

        long cost() {
            long m = low.lastKey();
            return m * ls - sumL + sumH - m * hs;
        }
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        long[] cost = new long[n-x+1];

        Median med = new Median();

        for(int i = 0; i < x; i++) med.insert(nums[i]);

        for(int i = 0; i <= n-x; i++) {
            cost[i] = med.cost();

            if(i < n-x) {
                med.erase(nums[i]);
                med.insert(nums[i+x]);
            }
        }

        long inf = Long.MAX_VALUE / 2;
        long[] prev = new long[n+1];
        long[] cur = new long[n+1];

        for(int j = 1; j <= k; j++) {
            Arrays.fill(cur,inf);

            for(int i = 1; i <= n; i++) {
                cur[i] = cur[i-1];

                if(i >= x && prev[i-x] != inf) {
                    cur[i] = Math.min(cur[i],
                        prev[i-x] + cost[i-x]);
                }
            }

            long[] temp = prev;
            prev = cur;
            cur = temp;
        }

        return prev[n];
    }
}
