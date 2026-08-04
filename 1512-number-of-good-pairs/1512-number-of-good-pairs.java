class Solution {
    public int numIdenticalPairs(int[] nums) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        int pairs=0;
        for(int key:nums){
            pairs+=freq.getOrDefault(key,0);
            freq.put(key,freq.getOrDefault(key,0)+1);
            
        }
       return pairs;

        
    }
}