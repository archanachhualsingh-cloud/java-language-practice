import java.util.*;
public class SumOfElementa {
    public static void main(String[] args){
        ArrayList<Integer> list=new ArrayList<>(List.of(1,5,8,3,21,14,6,7,9,10,11,54,33,67));
        int sum=0;
        for(Integer i : list){
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
