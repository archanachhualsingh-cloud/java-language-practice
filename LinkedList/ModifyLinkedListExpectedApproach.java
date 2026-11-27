class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class ModifyLinkedListExpectedApproach {
    static Node reverse(Node head){
        Node prev=null;
        Node curr=head;
        while(curr!=null){
           Node next=curr.next;
           curr.next=prev;
           prev=curr;
           curr=next;
        }
       return prev;
    }
    static Node modifyList(Node head){
        Node slow=head;
        Node fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        Node secondHalf=slow.next;
        slow.next=null;
         
        secondHalf=reverse(secondHalf);
        Node first=head;
        Node second= secondHalf;

        while(second!=null){
            int val = first.data;
            first.data=second.data-val;
            second.data=val;
            first=first.next;
            second=second.next;
        }
        slow.next=reverse(secondHalf);
        return head;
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
        Node head = new Node(13);
        head.next = new Node(11);
        head.next.next = new Node(5);
        head.next.next = new Node(6);
        head.next.next.next= new Node(7);
        printList(head);
        head=modifyList(head);
        printList(head);
    }
}
