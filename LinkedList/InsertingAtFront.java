import java.util.Scanner;
class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class InsertingAtFront {
    static Node insertFront(Node head,int y){
        Node newNode=new Node(10);
        newNode.next=head;
        return newNode;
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
        Node head=new Node(20);
        head.next=new Node(30);
        head.next.next=new Node(40);
        head.next.next.next=new Node(50);
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the value of new Node:");
        int x=sc.nextInt();
        head=insertFront(head,x);
        printList(head);
        sc.close();
    }
}
