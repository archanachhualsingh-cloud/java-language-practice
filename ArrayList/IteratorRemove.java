import java.util.*;
public class IteratorRemove{
     public static void main(String[] args){
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);
        Iterator<Integer> it = nums.iterator();
        while(it.hasNext()){
            int x = it.next();
            if(x==20){
                it.remove();
            }
            System.out.println(nums);
        }
        // for(Integer x : nums){
        //     if(x==20){
        //         nums.remove(x);
        //     }
        // }
        List<Integer> l =List.of(23,5446,778,23,77,96);
        System.out.println(l);

     }
}