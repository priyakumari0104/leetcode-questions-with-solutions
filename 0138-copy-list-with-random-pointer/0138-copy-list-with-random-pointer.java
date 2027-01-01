/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        HashMap<Node,Node>map=new HashMap<>();
        Node temp=head;
        Node newhead=null;
        Node prev=newhead;
        while(temp!=null){
            Node curr=new Node(temp.val);
            map.put(temp,curr);
            if(newhead==null){
                newhead=curr;
                prev=newhead;
            }else{
                prev.next=curr;
                prev=curr;
            }
            temp=temp.next;
        }
        temp=head;
        Node cr=newhead;
        while(temp!=null){
            if(temp.random==null){
                cr.random=null;
            }else{
                cr.random=map.get(temp.random);
            }
            temp=temp.next;
            cr=cr.next;
        }
        return newhead;
    }
}