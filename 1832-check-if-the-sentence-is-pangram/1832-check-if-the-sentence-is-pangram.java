class Solution {
    public boolean checkIfPangram(String sentence) {
        HashSet<Character> set=new HashSet<>();
        for(char i='a';i<='z';i++){
            set.add(i);
        }
        for(int i=0;i<sentence.length();i++){
            set.remove(sentence.charAt(i));
            if(set.isEmpty()){
                return true;
            }
        }
        return false;
    }
}