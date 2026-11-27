class Node{
    int data;
    Node next;
     public Node(int new_data){
        this.data=new_data;
        this.next=null;
     }
}
public class CreatingLinkedList{
    public static void main(String[] args){
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data);
            if(temp.next!=null){
                System.out.print("->");
            }
            temp=temp.next;
        }
    }
}