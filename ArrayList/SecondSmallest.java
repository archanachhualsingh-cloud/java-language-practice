import java.util.*;
public class SecondSmallest {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(5,8,2,3,11,13,7,21,35,22,53,72,89));
        int FirstS=Integer.MAX_VALUE;
        int SecondS=Integer.MAX_VALUE;
        for(Integer i : list){
            if(i < FirstS){
                SecondS=FirstS;
                FirstS=i;
            }else if(i > FirstS && i < SecondS){
                SecondS = i;
            }
        }
        System.out.println(SecondS);
    }
}
