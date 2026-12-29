/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        int max=Integer.MIN_VALUE;
        ListNode t1=head,t2=head;
        Stack<Integer> s= new Stack<>();
        List<Integer> l= new ArrayList<>();
        while(t2!=null){
            l.add(t1.val);
            t1=t1.next;
            t2=t2.next.next;
        }
        int c=0;
        while(t1!=null){
            s.push(t1.val);
            t1=t1.next;
        }
        while(!s.isEmpty()){
            max=Math.max(max,l.get(c++)+s.pop());
        }

        
   return max; }
}