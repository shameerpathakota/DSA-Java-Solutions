class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> stack = new Stack<>();
        stack.push(s.charAt(0));

        for(int i = 1; i < n; i++){
            char ch = s.charAt(i);
            if(stack.isEmpty()){
                stack.push(ch);
            }
            else{
                int diff = Math.abs(ch - stack.peek());
                if(diff == 1 || diff == 25){
                    stack.pop();
                }
                else{
                    stack.push(ch);
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for(Character ch : stack){
            result.append(ch);
        }

        return result.toString();
    }
}