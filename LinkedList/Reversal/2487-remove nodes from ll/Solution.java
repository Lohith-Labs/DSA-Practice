class Solution {
    public ListNode removeNodes(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode rev=reverse(head);
        ListNode temp=rev;
        while(temp!=null){
            while(temp.next!=null&&temp.val>temp.next.val){
                 temp.next=temp.next.next;
            }
            temp=temp.next;
        }
        return reverse(rev);
    }
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode cur=head;
        ListNode next=head;
        while(cur!=null){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        return prev;
    }
}