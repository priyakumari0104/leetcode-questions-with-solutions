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
    public boolean isPalindrome(ListNode head) {
        Stack<Integer>st=new Stack<>();
        ListNode temp=head;
        while(temp!=null){
            st.push(temp.val);
            temp=temp.next;
        }
        ListNode list2=new ListNode(Integer.MIN_VALUE);
        ListNode ptr=list2;
        while(st.size()!=0){
            ListNode nd=new ListNode(st.pop());
            ptr.next=nd;
            ptr=ptr.next;
        }
        temp=head;
        ptr=list2.next;
        while(temp.next!=null){
            if(temp.val==ptr.val){
                temp=temp.next;
                ptr=ptr.next;
            }else{
                return false;
            }

        }
        return true;
    }
}