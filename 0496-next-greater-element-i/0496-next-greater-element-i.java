class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        
        HashMap<Integer ,Integer> map=new HashMap<>();
        Stack<Integer> s=new Stack<>();
        for(int num:nums2){
            while(!s.isEmpty() && num >s.peek()){
                int t=s.pop();
                map.put(t,num);
            }
            s.push(num);
        }
        while(!s.isEmpty()){
            int ele=s.pop();
            map.put(ele,-1);
        }
        int res[]=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            res[i]=map.get(nums1[i]);

        }
        return res;
    }
}