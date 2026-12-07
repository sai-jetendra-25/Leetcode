class Solution {
    public boolean isPerfectSquare(int num) {
        long s = 0;
        long e = num;
        while (s <= e) {
            long mid = s + (e - s) / 2;
            if ((int) mid * mid == num) {
                return true;
            } else if ((int) mid * mid < num) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return false;
    }
}