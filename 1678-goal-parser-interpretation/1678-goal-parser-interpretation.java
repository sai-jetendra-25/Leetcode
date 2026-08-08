class Solution {
    public String interpret(String command) {
        StringBuilder res = new StringBuilder("");
        for (int i = 0; i < command.length(); i++) {
            if (command.charAt(i) == 'G') {
                res.append("G");
            }
            if (command.charAt(i) == '(' && command.charAt(i + 1) == ')') {
                res.append("o");
            }
            if (command.charAt(i) == '(' && command.charAt(i + 1) == 'a') {
                res.append("al");
            }
        }

        return res.toString();
    }
}