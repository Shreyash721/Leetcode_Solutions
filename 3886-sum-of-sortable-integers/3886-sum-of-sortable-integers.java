
import java.util.*;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] a = nums.clone();
        Arrays.sort(a);

        long ans = 0;

        for(int k = 1; k <= n; k++) {
            if(n % k != 0) continue;

            boolean ok = true;

            for(int i = 0; i < n && ok; i += k) {
                int[] pat = Arrays.copyOfRange(a,i,i+k);
                int[] pi = new int[k];

                for(int j = 1, len = 0; j < k; j++) {
                    while(len > 0 && pat[j] != pat[len]) len = pi[len-1];
                    if(pat[j] == pat[len]) len++;
                    pi[j] = len;
                }

                int j = 0;
                boolean found = false;

                for(int t = 0; t < 2*k-1; t++) {
                    int x = nums[i+t%k];

                    while(j > 0 && x != pat[j]) j = pi[j-1];
                    if(x == pat[j]) j++;

                    if(j == k) {
                        found = true;
                        break;
                    }
                }

                if(!found) ok = false;
            }

            if(ok) ans += k;
        }

        return (int)ans;
    }
}
