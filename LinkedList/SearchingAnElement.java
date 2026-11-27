class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class SearchingAnElement {
    static void isPresent(Node head, int x){
        Boolean found=false;
        if(head==null){
            System.out.println("List is empty");
        }
        while(head!=null){
            if(head.data==x){
              found=true;
              break;
            }
            head=head.next;
        }
        if(!found){
            System.out.println("\n elemet is not present!");
        }else{
            System.out.println("\n elemet is present");
        }
    }
    public static void printList(Node head){
        while(head!=null){
            System.out.print(head.data+"->");
            head=head.next;
        }
        System.out.print("Null");
    }
    public static void main(String[] args){
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(74);
        head.next.next.next.next=new Node(66);
        head.next.next.next.next.next=new Node(55);
        printList(head);
        isPresent(head,74);
    }
}
