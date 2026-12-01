class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = Math.min(a, Math.min(b, c));
        long high = 2_000_000_000L;
        long ans = 0;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long k = (mid / a) + (mid / b) + (mid / c)
                   - (mid / ab) - (mid / bc) - (mid / ac)
                   + (mid / abc);

            if (k >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) ans;
    }

    private long gcd(long x, long y) {
        if (y == 0) return x;
        return gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}