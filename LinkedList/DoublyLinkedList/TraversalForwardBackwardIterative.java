class Node{
    int data;
    Node next;
    Node prev;
    Node(int x){
        data = x;
        next= prev = null;
    }
}
public class TraversalForwardBackwardIterative {
    static void forwardTraverse(Node head){
        while(head!=null){
            System.out.print(head.data);
            if(head.next!=null){
                System.out.print("->");
            }
            head = head.next;
        }
        System.out.println();
    }
    static void backwardReverse(Node tail){
       while(tail!=null){
        System.out.print(tail.data);
          if(tail.prev!=null){
             System.out.print("<-");
          }
          tail=tail.prev;
       } 
    }
    public static void main(String[] args){
        Node head = new Node(25);
        Node second = new Node(43);
        Node third = new Node(67);

        head.next=second;
        second.prev=head;
        second.next=third;
        third.prev=second;
        forwardTraverse(head);
        backwardReverse(third);
    }
}
