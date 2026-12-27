class Solution {
    public ListNode sortList(ListNode head) {
    if(head==null||head.next==null){
        return head;
    }
    ListNode slow=head;
    ListNode fast=head;
    ListNode prev=null;
    while(fast!=null&&fast.next!=null){
        prev=slow;
        slow=slow.next;
        fast=fast.next.next;
    }
    prev.next=null;
    ListNode left=sortList(head);
    ListNode right=sortList(slow);
    return Merge(left,right);
    }
    public ListNode Merge(ListNode head1,ListNode head2){
        ListNode temp1=head1;
        ListNode temp2=head2;
        if(temp1==null&&temp2!=null){
            return temp2;
        }
        else if(temp2==null&&temp1!=null){
            return temp1;
        }
        ListNode dummy=new ListNode(0);
        ListNode temp=dummy;
        while(temp1!=null&&temp2!=null){
            if(temp1.val<temp2.val){
                temp.next=temp1;
                temp1=temp1.next;
                temp=temp.next;
            }
            else{
                temp.next=temp2;
                temp2=temp2.next;
                temp=temp.next;
            }
        }
        if(temp1!=null){
            temp.next=temp1;
        }
        if(temp2!=null){
            temp.next=temp2;
        }
        return dummy.next;
    }
}
