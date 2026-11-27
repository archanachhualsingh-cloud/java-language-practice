class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class DeleteAtEnd {
    static Node deleteEnd(Node curr){
        Node head = curr;
        if(head==null){
            return null;
        }
        if(head.next==null){
            return null;
        }
        while(head.next!=null){
            head=head.next;
        }
        head.next=null;
        return curr;
    }
    static void printList(Node head){
        while(head!=null){
            System.out.print(head.data + "->");
            head=head.next;
        }
        System.out.print("null");
    }
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head=deleteEnd(head);
        printList(head);
    }
}
