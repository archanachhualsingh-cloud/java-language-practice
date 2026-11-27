class Node{
    int data;
    Node prev;
    Node next;
    Node(int x){
        data = x;
        prev=next=null;
    }
}
public class DeleteAtEnd {
      public static Node delLast(Node head) {
      
        // Corner cases
        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return null;
        }

        // Traverse to the last node
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }

        // Update the previous node's next pointer
        if (curr.prev != null) {
            curr.prev.next = null;
        }

        // Return the updated head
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
        head=delLast(head);
        printList(head);
    }
}
