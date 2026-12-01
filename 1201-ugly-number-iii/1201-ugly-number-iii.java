class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ac = lcm(a,c);
        long abc = lcm(ab,c);

        long left = 1;
        long right = (long) n * Math.min(a, Math.min(b, c));

        while(left<right)
        {
            long mid = left + (right - left)/2;
            if(countUgly(mid,a,b,c,ab,bc,ac,abc)>=n)
                right = mid;
            else
                left = mid+1;
        }
        return (int)left;
    }
    long countUgly(long x,long a,long b,long c,long ab,long bc,long ac,long abc)
    {
        return (x/a) + (x/b) + (x/c) - (x/ab) - (x/bc) - (x/ac) + (x/abc);
    }
    long gcd(long x,long y)
    {
        while(y!=0)
        {
            long rem = x%y;
            x=y;
            y=rem;
        }
        return x;
    }
    long lcm(long x,long y)
    {
        return (x/gcd(x,y)) * y;
    }
}