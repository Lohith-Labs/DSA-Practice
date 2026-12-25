class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp1=list1;
        ListNode temp2=list2;
        if(temp1!=null&&temp2==null){
            return temp1;
        }
        else if(temp1==null&&temp2!=null){
            return temp2;
        }
        else if(temp1==null&&temp2==null){
            return temp1;
        }
            ListNode dammy=new ListNode( );
            ListNode temp=dammy;
            ListNode head=dammy;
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
            while(temp1!=null){
                temp.next=temp1;
                temp1=temp1.next;
                temp=temp.next;
            }
            while(temp2!=null){
                temp.next=temp2;
                temp2=temp2.next;
                temp=temp.next;
            }
        return head.next;
    }
}