class Solution {
    public boolean isPalindrome(int x) {
        int rev=0;
        int rem=0;
        double org =x;
        while(x>0){
            rem=x%10;
            rev=rev*10+rem;
            x/=10;
        }
        return org==rev;
    }
}