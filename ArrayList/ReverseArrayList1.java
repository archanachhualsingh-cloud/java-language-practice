import java.util.*;
public class ReverseArrayList1 {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(4,2,6,9,10,13,23,55,73,66,26));  
        Collections.reverse(list); 
        System.out.println(list);
    }
}
