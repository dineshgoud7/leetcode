class Solution {
    public String removeStars(String s) {
        Stack<Character> stack=new Stack<>();
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)){
                stack.push(ch);
            }
            if(ch=='*' && !stack.isEmpty()){
                stack.pop();
            }
        }
        String str="";
        while(!stack.isEmpty()){
            str=stack.peek()+str;
            stack.pop();
        }
        return str;
    }
}