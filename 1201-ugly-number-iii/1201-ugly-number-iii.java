class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);
        long l = 1, r = 2000000000L;
        while(l < r) {
            long mid = l + (r-l)/2;
            long cnt = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;
            if(cnt >= n) r = mid;
            else l = mid+1;
        }
        return (int)l;
    }
    private long gcd(long a,long b) {
        while(b != 0) {
            long t = b;
            b = a%b;
            a = t;
        }
        return a;
    }
    private long lcm(long a,long b) {
        return (a/gcd(a,b))*b;
    }
}