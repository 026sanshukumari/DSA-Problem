class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> s = new Stack<>();
        for(int ast : asteroids){
            boolean alive = true;
            while(alive && !s.isEmpty() && s.peek() > 0 && ast < 0){
                if(s.peek() < Math.abs(ast)){
                    s.pop();
                }else if(s.peek() == Math.abs(ast)){
                    s.pop();
                    alive = false;
                }else{
                    alive = false;
                }
            }
            if(alive){
                s.push(ast);
            }
        }
        int[] ans = new int[s.size()];
        for(int i=s.size() - 1; i>=0; i--){
            ans[i] = s.pop();
        }
        return ans;
    }
}