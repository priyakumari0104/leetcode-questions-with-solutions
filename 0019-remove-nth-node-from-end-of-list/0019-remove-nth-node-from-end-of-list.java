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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len=0;
        ListNode  temp=head;
        while(temp!=null){
            len++;
            temp=temp.next;
        }
        if(len==n){
            return head.next;
        }
        int rem=len-n;
        temp=head;
        ListNode prev=temp;
        ListNode curr=prev;
        for(int i=0;i<rem;i++){
            prev=temp;
            temp=temp.next;
        }
        prev.next=prev.next.next;
        return curr;
    }
}