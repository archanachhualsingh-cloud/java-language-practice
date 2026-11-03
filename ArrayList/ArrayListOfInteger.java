import java.util.*;
public class ArrayListOfInteger{
   public static void main(String[] args){
    ArrayList<Integer> list = new ArrayList<>();
    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);
    list.add(50);   
    list.add(20);        

    // Iterator<Integer> it = list.iterator();
    // while(it.hasNext()){
    //     int x = it.next();
    //     System.out.println(x);
    // }
    // for(Integer i : list){
    //     if(i==20){
    //         list.remove(i);
    //     }
    // }
   //  for(int i=0; i<list.size(); i++){
   //     System.out.println(list.get(i));
   //  } 
   // list.remove(3);
   // list.remove(Integer.valueOf(30));
   // list.removeFirst();
   // list.removeLast();
   // list.clear();
   // System.out.println(list.contains(60));
   // System.out.println(list.indexOf(30));
   // System.out.println(list.lastIndexOf(20));
   // System.out.println(list);
   ArrayList<Integer> list1 = new ArrayList<>(list);
   System.out.println(list1);
   }
}