class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> l = new ArrayList<>();
        for (int num : nums) {
            if (!set.add(num)) {
                l.add(num);

            }

        }
        return l;

    }
}