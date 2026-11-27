import java.util.*;
public class LargestElement {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(10,20,45,67,2,5,7,3,105,7,22,25,27,89,35));
        int largest = 0;
        for(Integer i : list){
            if(largest< i){
                largest=i;
            }
        }
        System.out.println(largest);
    }
}
