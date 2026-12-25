class Solution {
    public ListNode removeElements(ListNode head, int val) {
       
        while(head!=null){
            if(head.val==val){
            head=head.next;
            }
            else{
                break;
            }
        }
         if(head==null){
            return head;
        }
        ListNode temp=head.next;
        ListNode prev=head;
        while(temp!=null){
            if(temp.val==val){
                prev.next=temp.next;
                temp=temp.next;
            }
            else{
                prev=temp;
                temp=temp.next;
            }

        }
        return head;
    }
}