import java.util.*;
public class FequencyOdElement {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>(List.of(3,6,8,11,42,73,68,83,95,54,92,6));
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element: ");
        int x=sc.nextInt();
        int count =0;
        for(Integer i : list){
            if(i==x){
               count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
