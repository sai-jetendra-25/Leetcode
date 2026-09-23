class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int c = 0;
        for (int x : arr1) {
            int l = 0;
            int r = arr2.length - 1;
            boolean valid = false;
            while (l <= r) {
                int mid = l + (r - l) / 2;
                if (Math.abs(x - arr2[mid]) <= d) {
                    valid =true;
                    break;
                } 
                else if (arr2[mid] < x) {
                    l = mid + 1;
                } 
                else {
                    r = mid - 1;
                }
            }

            if (!valid) {
                c++;
            }
        }
        return c;
    }
}