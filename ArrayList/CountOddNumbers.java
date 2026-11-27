import java.util.*;
public class CountOddNumbers {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(3,1,7,10,16,22,34,36,55,77,21));
        int count=0;
        for(Integer i : list){
            if( i  % 2 !=0){
                count++;
                System.out.println(i);
            }
        }
        System.out.println(count);
    }
}
