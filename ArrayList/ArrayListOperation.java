import java.util.*;
public class ArrayListOperation {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(1,6,9,4,6,33,10,79,35,26,23,89,11,72));
        // insert at beginning
        list.addFirst(12);
        System.out.println(list);
        // insert at last
        list.add(35);
        System.out.println(list);
        //insert at middle
        list.add(6,10);
        System.out.println(list);
        //Delete first occurence
        list.add(22);
        list.add(5,22);
        System.out.println(list);
        list.remove(Integer.valueOf(22));
        //Delete last occurence
        System.out.println(list);
        list.remove(list.lastIndexOf(22));
        System.out.println(list);
        //Delete all occurence
        list.add(44);
        list.add(4,44);
        System.out.println(list);
        list.removeAll(Collections.singleton(44));
        System.out.println(list);
        //Reomve  all even numbers
        list.removeIf(x-> x%2==0);
        System.out.println(list);
        //Remove all odd numbers
        list.removeIf(x->x%2!=0);
        System.out.println(list);
        //Remove all negative numbers
        list.add(-4);
        list.add(56);
        list.add(-22);
        list.add(11);
        list.add(-6);
        list.add(110);
        list.add(25);
        list.add(23);
        System.out.println(list);
        list.removeIf(x-> x<0);
        System.out.println(list);
        //Remove all elements greater than X
        Scanner sc = new Scanner(System.in);
        System.out.println("Emter the target element");
        int X= sc.nextInt();
        list.removeIf(x -> x>X);
        System.out.println(list);
        sc.close();
    }
}
