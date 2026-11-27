import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class InsertionAtEnd {
    public static Node insertAtEnd(Node head,int x){
        Node newNode=new Node(x);
        if(head==null){
            return newNode;
        }
        Node last = head;
        while(last.next!=null){
            last=last.next;
        }
        last.next=newNode;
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
    }
    public static void main(String[] args){
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value for last new node");
        int x = sc.nextInt();
        head=insertAtEnd(head,x);
        printList(head);
        sc.close();
    }
}
