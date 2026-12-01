class Solution {
    public long ab, bc, ac, abc;
    private long gcd(long x, long y){
        while(y != 0){
            long temp = x % y;
            x = y;
            y = temp;
        }

        return x;
    }

    private long lcm(long x, long y){
        return x / gcd(x, y) * y;
    }

    private long count(long x, long a, long b, long c){
        long count = (x / a) + (x / b) + (x / c);

        count -= x / ab;
        count -= x / ac;
        count -= x / bc;

        count += x / abc;

        return count;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {

        ab = lcm(a, b);
        bc = lcm(b, c);
        ac = lcm(a, c);
        abc = lcm(ab, c);

        long l = 1;
        long r = 2000000000L;
        long result = r;

        while(l <= r){
            long mid = l + (r - l) / 2;
            if(count(mid, a, b, c) >= n){
                result = mid;
                r = mid - 1;
            }
            else {
                l = mid + 1;
            }
        }

        return (int) result;
    }
}