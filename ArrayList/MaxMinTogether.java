import java.util.*;
public class MaxMinTogether {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(45,23,36,78,91,22,11,13,15,16,11,11,23));
        int Max=0;
        int Min=Integer.MAX_VALUE;
        for(Integer i : list){
            if(i>Max){
                Max=i;
            }
            if(i<Min){
                Min=i;
            }
        }
        System.out.println("Max: "+Max+"Min: "+Min);
    }
}
