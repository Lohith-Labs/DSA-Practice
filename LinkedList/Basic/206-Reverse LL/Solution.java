class Solution {
    public ListNode reverseList(ListNode head) {
        
        
            if(head==null){
                return head;
            }
        ListNode prev=null;
        ListNode cur=head;
        ListNode next=head;
        while(cur!=null){
            next=next.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        return prev;
    }
}