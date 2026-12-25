class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode i=head;
        ListNode j=head;
        while(j!=null&&j.next!=null){
            i=i.next;
            j=j.next.next;
        }
        return i;
    }
}