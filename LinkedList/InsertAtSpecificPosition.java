class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class InsertAtSpecificPosition {
    public static Node insertionSpecific(Node head, int pos, int val){
        if(pos<1){
            return head;
        }
        if(pos == 1){
            Node newNode =new Node(val);
            newNode.next=head;
            return newNode;
        }
        Node curr = head;
        for(int i=1;i<pos-1 && curr!=null;i++){
            curr=curr.next;
        }
        if(curr==null){
            return head;
        }
        Node newNode = new Node(val);
        newNode.next=curr.next;
        curr.next=newNode;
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
        head.next.next=new Node(40);
        head.next.next.next=new Node(50);
        int pos = 3;
        int val=30;
        head=insertionSpecific(head,pos,val);
        printList(head);
    }
}
