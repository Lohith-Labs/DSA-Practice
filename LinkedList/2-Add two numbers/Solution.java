class Solution {
    ListNode head;
    ListNode tail;
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1=l1;
        ListNode temp2=l2;
        int carry=0;
        while(temp1!=null&&temp2!=null){
            int digit=(temp1.val+temp2.val+carry)%10;
            carry=(temp1.val+temp2.val+carry)/10;
            add(digit);
            temp1=temp1.next;
            temp2=temp2.next;
        }
        while(temp1!=null){
            int digit=(temp1.val+carry)%10;
            carry=(temp1.val+carry)/10;
            add(digit);
            temp1=temp1.next;
        }
         while(temp2!=null){
            int digit=(temp2.val+carry)%10;
            carry=(temp2.val+carry)/10;
            add(digit);
            temp2=temp2.next;
        }
        if(carry>0){
            add(carry);
        }
        return head;
        
    }
    void add(int x){
        ListNode newnode=new ListNode(x);
        if(head==null){
            head=newnode;
            tail=newnode;
            return;
        }
        tail.next=newnode;
        tail=newnode;
    }
}