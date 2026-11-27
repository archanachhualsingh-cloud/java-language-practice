class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class DeleteAtSpecificPosition {
    static Node deleteSpecific(Node curr, int pos){
        Node head=curr;
        if(head==null){
            return null;
        }
        if(pos<=1){
            return null;
        }
        for(int i=1;i<=pos-1 && head!=null;i++){
          head=head.next;
        }
        Node pre=head;
        
        head=head.next;
        
        pre.next=head.next;
        return curr;
    }
    static void printList(Node head){
        while(head!=null){
            System.out.print(head.data+"->");
            head=head.next;
        }
        System.out.print("null");
    }
    public static void main(String[] args){
        Node head = new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        head = deleteSpecific(head, 3);
        printList(head);
    }
}
