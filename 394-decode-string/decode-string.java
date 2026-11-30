class Solution {
    public String decodeString(String s) {
       Deque<Integer> CountStack = new ArrayDeque<>();
       Deque<StringBuilder> St_Stack  = new ArrayDeque<>();
       int number = 0;
       StringBuilder curr = new StringBuilder();
       for(char ch : s.toCharArray()){
        if(Character.isDigit(ch)){
            number = number*10+(ch-'0');

        }
        else if(ch=='['){
            CountStack.push(number);
            St_Stack.push(curr);
            number = 0;
            curr = new StringBuilder();

        }
        else if(ch==']'){
         int repeatCount =CountStack.pop();
         StringBuilder prev =  St_Stack.pop();
         for(int i =1;i<=repeatCount;i++ ){
            prev.append(curr);
         }
         curr = prev;
        }
        else {
         curr.append(ch);   
        }
       } 
       return curr.toString();
    }
}