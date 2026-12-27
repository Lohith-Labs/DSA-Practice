class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null||head.next==null){
            return head;
        }
        if(k==0){
            return head;
        }
        ListNode slow=head;
        ListNode fast=head;
        for(int i=0;i<k;i++){
             if(fast==null){
                return head;
             }
             fast=fast.next;
        }
        ListNode newhead=reverse(slow,k);
        while(fast!=null){
            slow.next=fast;
            ListNode link=slow;
            slow=fast;
            for(int i=0;i<k;i++){
                if(fast==null){
                    return newhead;
                }
                fast=fast.next;
            }
            ListNode temp=reverse(slow,k);
            link.next=temp;
        }
        return newhead;
    }
    public ListNode reverse(ListNode head,int k){
        ListNode prev=null;
        ListNode cur=head;
        ListNode next=head;
        while(cur!=null&&k>0){
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
            k--;
        }
        return prev;
    }
}