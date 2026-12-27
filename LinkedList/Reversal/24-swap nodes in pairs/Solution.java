lass Solution {
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode dummy=new ListNode(0);
        ListNode temp1=dummy;
        ListNode curr=head;
        while(curr!=null && curr.next!=null){
            temp1.next=curr.next;
            curr.next=curr.next.next;
            temp1.next.next=curr;
            curr=curr.next;
            temp1=temp1.next.next;
        }
        return dummy.next;
    }
}