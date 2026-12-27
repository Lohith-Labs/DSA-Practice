lass Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp1=head;
        int r=right;
        int l=left;
        if(temp1==null||left==right){
            return temp1;
        }
       ListNode link=null;
       while(l>1){
        link=temp1;
        temp1=temp1.next;
        l--;
    }
    ListNode temp2=head;
    while(r>1){
        temp2=temp2.next;
        r--;
    }
        ListNode prev=temp2.next;
        ListNode cur=temp1;
        ListNode next=temp1;
        int count=right-left+1;
        while(count>0){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
            count--;
        }
        if(link==null){
            return prev;
        }
        link.next=prev;
        return head;
    }
}