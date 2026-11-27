class Node{
    int data;
    Node prev;
    Node next;
    Node(int x){
        data=x;
        prev=next=null;
    }
}
public class InsertionAtBeginning {
    static Node insertAtFront(Node head, int x){
        Node newNode = new Node(x);
        if( head== null){
            return newNode;
        }
        newNode.next=head;
        head.prev=newNode;
        return newNode;
    }
    static void printList(Node head){
        while(head!=null){
            System.out.print(head.data);
            if(head.next!=null){
                System.out.print("<->");
            }
            head=head.next;
        }
        System.out.println();
    }
    public static void main(String[] args){
        Node head = new Node(34);
        Node second = new Node(56);
        Node third = new Node(78);
        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;
        printList(head);
        head=insertAtFront(head, 90);
        printList(head);
    }
}
