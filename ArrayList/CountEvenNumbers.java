import java.util.*;
public class CountEvenNumbers {
    public static void main(String[] args){
     ArrayList<Integer> list = new ArrayList<>(List.of(4,6,7,12,15,17,21,3,2,44,88,90,24,36));
     int count = 0;
     for(Integer i : list){
        if(i%2 == 0){
            count++;
            System.out.println(i);
        }
     }
     System.out.println(count);
    }
}
