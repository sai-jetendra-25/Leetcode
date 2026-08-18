class Solution {
    public String reverseVowels(String s) {
        int l = 0;
        int r = s.length() - 1;
        char[] arr = s.toCharArray();
        while (l < r) {
            if (isvowel(arr[l]) && isvowel(arr[r])) {
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;
                r--;
            } else if (!isvowel(arr[l])) {
                l++;
            } else
                r--;
        }
        return new String(arr);

    }

    boolean isvowel(char c){
        c=Character.toLowerCase(c);
            if(c=='a'||c=='e'||c=='i'|| c=='o'|| c=='u'){
                return true;
            }
            return false;
        }
}