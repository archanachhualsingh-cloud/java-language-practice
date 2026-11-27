class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class ReverseLinkedListRecursive {
    static Node reverseList(Node head){
        if(head == null || head.next == null){
            return head;
        }
        Node rest = reverseList(head.next);
        head.next.next = head;
        head.next = null;
        return rest;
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
        Node head = new Node(10);
        head.next = new Node(35);
        head.next.next = new Node(67);
        head.next.next.next = new Node(82);
        printList(head);
        head = reverseList(head);
        printList(head);
    }
}
