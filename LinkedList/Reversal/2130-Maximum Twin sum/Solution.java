class Solution {
    public int pairSum(ListNode head) {
        //finding mid
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode newhead=reverse(slow);
        ListNode temp=head;
        int max=0;
        while(newhead!=null){
            int sum=newhead.val+temp.val;
            max=Math.max(sum,max);
            newhead=newhead.next;
            temp=temp.next;
        }
        return max;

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