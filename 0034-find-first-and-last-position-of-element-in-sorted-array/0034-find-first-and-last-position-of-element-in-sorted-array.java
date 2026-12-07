class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = FirstIndex(nums, target);
        int last = LastIndex(nums, target);
        return new int[]{first, last};
    }
    static int FirstIndex(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        int ans = -1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] < target) {
                s = mid + 1;
            } 
            else if (arr[mid] > target) {
                e = mid - 1;
            } 
            else {
                ans = mid;
                e = mid - 1;
            }
        }
        return ans;
    }

    static int LastIndex(int[] arr, int target) {
        int s = 0;
        int e = arr.length - 1;
        int ans = -1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] < target) {
                s = mid + 1;
            } 
            else if (arr[mid] > target) {
                e = mid - 1;
            } 
            else {
                ans = mid;
                s = mid + 1;
            }
        }
        return ans;
    }
}
