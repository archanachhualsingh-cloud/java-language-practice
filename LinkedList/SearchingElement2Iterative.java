class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class SearchingElement2Iterative {
    static Boolean searchKey(Node head,int key){
        while(head!=null){
            if(head.data==key){
                return true;
            }
            head=head.next;
        }
        return false;
    }
    public static void printList(Node head){
        while(head!=null){
            System.out.println(head.data+"->");
            head=head.next;
        }
        System.out.println("Null");
    }
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(25);
        head.next.next=new Node(55);
        head.next.next.next=new Node(67);
        head.next.next.next.next=new Node(82);
        int key=25;
        System.out.println(searchKey(head,key));
    }
}
