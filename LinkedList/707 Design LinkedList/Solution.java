class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class MyLinkedList {
    Node head;
    public MyLinkedList() {
        
    }
    
    public int get(int index) {
        if(index<0 || head==null){
            return -1;
        }
        int count=0;
        Node temp=head;
        while(temp!=null){
            if(index==count){
                return temp.data;
            }
            temp=temp.next;
            count++;
        }
        return -1;
    }
    
    public void addAtHead(int val) {
        Node newnode=new Node(val);
        if(head==null){
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    
    public void addAtTail(int val) {
        Node newnode=new Node(val);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    
    public void addAtIndex(int index, int val) {
        Node newnode=new Node(val);
        if(head==null&&index>1){
            return;
        }
        if(index==0){
            newnode.next=head;
            head=newnode;
            return;
        }
        int count=1;
        Node temp=head;
        while(temp!=null){
            if(index==count){
                newnode.next=temp.next;
                temp.next=newnode;
                return;
            }
            temp=temp.next;
            count++;
        }

    }
    
    public void deleteAtIndex(int index) {
        if(head==null){
            return;
        }
        if(index==0){
            head=head.next;
            return;
        }
        Node temp=head.next;
        Node prev=head;
        int count=1;
        while(temp!=null){
            if(count==index){
                prev.next=temp.next;
                return;
            }
            prev=temp;
            temp=temp.next;
            count++;
        }

    }
}
