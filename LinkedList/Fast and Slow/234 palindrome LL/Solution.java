class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        //slow=miidle node
        //reverse from middle
        ListNode prev=null;
        ListNode cur=slow;
        ListNode next=slow;
        while(cur!=null){
            next=next.next;
            cur.next=prev;
            prev=cur;
            cur=next;
        }
        //checking from last lo middle for plaindrome
       ListNode temp=head;
        while(prev!=null){
            if(temp.val!=prev.val){
                return false;
            }
            temp=temp.next;
            prev=prev.next;
        }
        return true;
    }
}