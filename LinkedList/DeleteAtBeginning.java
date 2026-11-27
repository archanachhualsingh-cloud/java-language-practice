class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class DeleteAtBeginning {
    public static Node deleteBegin(Node head){
        if(head==null){
            return null;
        }
        return head.next;
    }
    public static void printList(Node head){
        while(head!=null){
            System.out.print(head.data);
            if(head.next!=null){
                System.out.print("->");
            }
            head=head.next;
        }
    }
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head=deleteBegin(head);
        printList(head);
    }
}
