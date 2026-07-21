class Solution {
    public int maxDistance(int[] colors) {
        int d=0;
      for(int i=0;i<colors.length;i++){
        for(int r=i+1;r<colors.length;r++){
            if(colors[i]!=colors[r]){
                d=Math.max(d,r-i);
            }

        }
      }
      return d;
        
    }
}