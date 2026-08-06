class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = left; i <= right; i++) {
            int val = i;
            while (val > 0) {
                int d = val % 10;
                if (d == 0 || i % d != 0) {
                    break;
                }
                val /= 10;
            }
            if (val == 0)
                res.add(i);
        }
        return res;

    }
}