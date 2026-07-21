class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int[] ans=new int[n];
        for(int left=0;left<n;left++){
        int max=-1;
       for(int r=left+1;r<n;r++){
        if(arr[r]>max){
            max=arr[r];
        }

        }
        ans[left]=max;
       }
       return ans;
        
    }
}