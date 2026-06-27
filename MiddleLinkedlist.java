package Zohoround2;
class Node{
    int val;
    Node next;
    public Node(int val){
        this.val=val;
    }
    public Node middleofthelinkedlist(Node head){
        Node fast=head;
        Node slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
}
public class MiddleLinkedlist {
    public static void main(String[] args) {
        Node head=new Node(1);
        head.next=new Node(2);
        head.next.next=new Node(3);
        head.next.next.next=new Node(4);
        head.next.next.next.next=new Node(5);

        System.out.println(head.middleofthelinkedlist(head).val);
    }
}
