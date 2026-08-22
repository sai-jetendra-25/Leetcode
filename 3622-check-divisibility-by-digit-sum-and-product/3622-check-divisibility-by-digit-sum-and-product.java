class Solution {
    public boolean checkDivisibility(int n) {
        int orig = n;
        int sum = 0;
        int prod = 1;
        while (n > 0) {
            int d = n % 10;
            sum += d;
            prod *= d;
            n /= 10;
        }
        return orig % (sum + prod)==0;

    }
}