import java.util.ArrayList;
class Node{
    int data;
    Node next;
    Node(int x){
        data=x;
        next=null;
    }
}
public class ModifyLinkedListNaiveApproach{
    static Node modifyList(Node head){
        ArrayList<Integer> values = new ArrayList<>();
        for(Node curr=head; curr!=null;curr=curr.next){
            values.add(curr.data);
        }  
        int left=0;
        int right=values.size()-1;
        while(left<right){
            int value = values.get(left);
            values.set(left,values.get(right)-value);
            values.set(right,value);
            left++;
            right--;
        }
        Node curr = head;
        for(int val:values){
            curr.data=val;
            curr=curr.next;
        }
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
        head.next.next.next = new Node(7);
        head.next.next.next.next = new Node(6);
        printList(head);
        head=modifyList(head);
        printList(head);
    }
}  