class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(char i:s.toCharArray()){
            if(!st.isEmpty() && isCons(st.peek(), i)){
                st.pop();
            }
            else{
                st.push(i);
            }
        }
        StringBuilder res= new StringBuilder();
        while(!st.isEmpty()) res.append(st.pop());
        System.out.print(isCons('a', 'b'));
        return res.reverse().toString();
    }
    static boolean isCons(char a, char b){
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}