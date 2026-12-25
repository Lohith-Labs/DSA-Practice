class Solution {
    public Node reverse(Node head) {
        // code here
        Node pre=null;
        Node cur=head;
        Node next=head;
        while(next!=null){
            next=cur.next;
            cur.next=pre;
            cur.prev=next;
            pre=cur;
            cur=next;
        }
        return pre;
    }
}