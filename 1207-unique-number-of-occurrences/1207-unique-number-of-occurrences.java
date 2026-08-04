class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int key : arr) {
            freq.put(key, freq.getOrDefault(key, 0) + 1);
        }
        HashSet<Integer> hs = new HashSet<>();
        for(int temp: freq.values()){
    if(hs.contains(temp))
    {
        return false;
    }
        hs.add(temp);

        }  
    return true;
        }
}