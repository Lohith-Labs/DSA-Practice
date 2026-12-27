class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode dummy=new ListNode();
        ListNode temp=dummy;
        while(head!=null){
            if(head.next!=null&&head.val==head.next.val){
                while(head.next!=null&&head.val==head.next.val){
                     head=head.next;
            }
            head=head.next;
            }
            else{
                temp.next=head;
                temp=temp.next;
                head=head.next;
            }
        }
        temp.next=null;
        return dummy.next;
    }
}