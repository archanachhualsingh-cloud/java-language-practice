class Node{
    int data;
    Node prev;
    Node next;
    Node(int x){
        data=x;
        prev=next=null;
    }
}
public class CreatingDLinkedList{
    public static void main(String[] args){
        Node head = new Node(15);

        head.next = new Node(56);
        head.next.prev = head;

        head.next.next = new Node(67);
        head.next.next.prev = head.next;

        head.next.next.next= new Node(94);
        head.next.next.next.prev = head.next.next;

        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data);
            if(temp.next!=null){
                System.out.print("<->");
            }
            temp=temp.next;
        }
    }
}