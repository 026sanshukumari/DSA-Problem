class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        for(int i=0; i<tokens.length; i++){
            String str = tokens[i];
            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/")){
                int b = s.pop();
                int a = s.pop();

                int res = 0;
                if(str.equals("+")){
                    res = a + b;
                }else if(str.equals("-")){
                    res = a - b;
                }else if(str.equals("*")){
                    res = a * b;
                }else if(str.equals("/")){
                    res = a / b;
                }
                s.push(res);
            }else{
                s.push(Integer.parseInt(str));
            }
        }
        return s.pop();
    }
}