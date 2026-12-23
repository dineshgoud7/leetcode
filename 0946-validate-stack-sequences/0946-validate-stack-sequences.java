class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Stack<Integer> stack=new Stack<>();
        int i=0;
        int j=0;
        while(i<popped.length){
            if(j<pushed.length && stack.isEmpty()){
                stack.push(pushed[j]);
                j++;
            }else if(popped[i]!=stack.peek() && j<pushed.length){
                stack.push(pushed[j]);
                j++;
            }
            if(stack.peek()==popped[i]){
                stack.pop();
                i++;
            }else if(stack.peek()!=popped[i] && j>=pushed.length){
                return false;
            }
        }
        if(stack.isEmpty()){
            return true;
        }
        return false;
    }
}