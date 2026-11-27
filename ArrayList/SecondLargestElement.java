import java.util.*;
public class SecondLargestElement {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(23,55,67,89,20,13,11,10,9,7,21,5,4));
        int FirstL=0;
        int SecondL=0;
        for(Integer i : list){
            if(i > FirstL){
                SecondL=FirstL;
                FirstL=i;
            }else if(i < FirstL && i > SecondL){
                SecondL=i;
            }
        }
        System.out.println(SecondL);
    }
}
