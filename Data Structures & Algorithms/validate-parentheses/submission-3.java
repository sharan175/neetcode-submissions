class Solution {
    public boolean isValid(String s) {
        Stack<Character> p=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
              p.push(')');
            }
            else if(s.charAt(i)=='{'){
                p.push('}');
            }
            else if(s.charAt(i)=='['){
                p.push(']');
            }
            else{
                if(!p.isEmpty() && p.peek()==s.charAt(i)){
                    p.pop();
                }
                else{
                    return false;
                }
            }
        }
        return p.isEmpty();
    }
}
