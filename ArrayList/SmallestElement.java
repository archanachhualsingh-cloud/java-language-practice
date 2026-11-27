import java.util.*;
public class SmallestElement {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<Integer>(List.of(11,3,5,9,12,3,1,8,21,18,17,16));
        int smallest = Integer.MAX_VALUE;
        for(Integer i : list){
            if(smallest>i){
                smallest=i;
            }              
        }
        System.out.println(smallest);
    }
}
