
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> list  = new ArrayList<>();
        ListNode temp = head ;
        //traverse list 
        while (temp !=null){
            list.add(temp.val);
            temp = temp.next ;
        }
        int n = list.size();
        int[] ans =new int[n];
        Deque<Integer> st = new ArrayDeque<>();
// logic if current day is greater than preday then insert current day in prevday value
        for(int i = 0; i< n ; i++){
            while(!st.isEmpty() && list.get(i)> list.get(st.peek())){
                int preDay = st.pop();
                ans[preDay]=list.get(i);

            }
            //i have to push current day 
            st.push(i);
        }
        return ans;
    }
}