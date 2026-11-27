class Node{
    int data;
    Node prev;
    Node next;
    Node(int x){
        data=x;
        prev=next=null;
    }
}
public class InsertAtSpecificPosition {
    static Node insertAtSpecPos(Node head, int p, int x){
        Node curr = head;
        for(int i=1;i<p;i++){
            curr=curr.next;
        }
        Node newNode = new Node(x);
        newNode.next = curr.next;
        newNode.prev = curr;
        curr.next = newNode;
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
        Node head = new Node(56);
        Node sec = new Node(44);
        Node third = new Node(37);
        Node fourth = new Node(22);
        head.next = sec;
        sec.prev = head;
        sec.next = third;
        third.prev = sec;
        third.next = fourth;
        fourth.prev = third;
        printList(head);
        insertAtSpecPos(head, 3, 99);
        printList(head);
    }
}
