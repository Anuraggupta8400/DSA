class Solution {
    public String removeKdigits(String num, int k) {
     Deque<Character> st = new ArrayDeque<>();
      for(char ch: num.toCharArray()){
        while(!st.isEmpty() && k>0 && st.peek()> ch){
             
            st.pop();
            k--;
        }
        st.push(ch);
      }
      //for k removal 
      while(!st.isEmpty() && k>0){
        st.pop();
        k--;
      }

    // adding ans in strign format 
    StringBuilder ans = new StringBuilder();
    while(!st.isEmpty()){
        ans.append(st.peek());
        st.pop();
    }
       ans.reverse();
       //removing leading zero 
       int index =0;
       while(index<ans.length() && ans.charAt(index)=='0'){
        index++;
       }        
       String result = ans.substring(index);
       if(result.length()==0){
        return "0";

       }
       else{
        return result;
       }
    }
}