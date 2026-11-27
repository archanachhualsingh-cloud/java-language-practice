class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class SearchingElement3Recursive {
    static Boolean searchKey(Node head, int key){
        if(head==null){
            return false;
        }
        if(head.data==key){
            return true;
        }
        return searchKey(head.next,key);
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
        head.next= new Node(26);
        head.next.next=new Node(55);
        head.next.next.next=new Node(88);
        head.next.next.next.next=new Node(77);
        printList(head);
        int key=56;
        System.out.println(searchKey(head,key));
    }
}
