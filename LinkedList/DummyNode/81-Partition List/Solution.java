class Solution {
    public ListNode partition(ListNode head, int x) {
        if(head==null||head.next==null){
            return head;
        }
        ListNode temp=head;
        ListNode dummy1=new ListNode(0);
        ListNode dummy2=new ListNode(0);
        ListNode temp1=dummy1;
        ListNode temp2=dummy2;
        while(temp!=null){
            if(temp.val<x){
                temp1.next=temp;
                temp1=temp1.next;
                temp=temp.next;
            }
            else{
                temp2.next=temp;
                temp=temp.next;
                temp2=temp2.next;
            }
        }
            temp2.next=null;
            temp1.next=dummy2.next;
            return dummy1.next;
        
    }
}