class Node{
    int data;
    Node prev;
    Node next;
    Node(int x){
        data=x;
        prev=next=null;
    }
}
public class InsertAtEnd {
    static Node insertAtEnd(Node head, int x){
        Node curr = head;
        while(curr.next!=null){
            curr=curr.next;
        }
        Node newNode = new Node(x);
        curr.next=newNode;
        newNode.prev=curr;
        return head;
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
        Node head = new Node(35);
        Node sec = new Node(86);
        Node third = new Node(23);
        head.next = sec;
        sec.prev = head;
        sec.next = third;
        third.prev = sec;
        printList(head);
        head=insertAtEnd(head,89);
        printList(head);
    }
}
