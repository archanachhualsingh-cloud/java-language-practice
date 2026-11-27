class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class ReverseLinkedListIterative {
    static Node reverse(Node head){
        Node curr=head;
        Node prev=null;
        
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
    public static void printList(Node head){
        while(head!=null){
            System.out.print(head.data);
            if(head.next!=null){
                System.out.print("->");
            }
            head=head.next;
        }
        System.out.println();
    }
    public static void main(String[] args){
        Node head = new Node(11);
        head.next = new Node(22);
        head.next.next = new Node(33);
        head.next.next.next = new Node(44);
        printList(head);
        head = reverse(head);
        printList(head);
    }
}
