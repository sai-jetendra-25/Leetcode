class Solution {
    public boolean uniformArray(int[] nums) {
        boolean hasOdd = false;
        boolean hasEven = false;

        for (int x : nums) {
            if (x % 2 == 0)
                hasEven = true;
            else
                hasOdd = true;
        }

        if (!hasOdd || !hasEven)
            return true;
        return true;
    }
}