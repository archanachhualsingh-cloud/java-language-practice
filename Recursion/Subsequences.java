import java.util.*;
public class Subsequences {
    static void subsequence(int[] arr,int i,ArrayList<Integer> nums){
        
        if(i>=arr.length){
            System.out.println(nums);
            return;
        }
        nums.add(arr[i]);
        subsequence(arr, i+1,nums);
        nums.remove(Integer.valueOf(arr[i]));
        subsequence(arr, i+1,nums);
    }
    public static void main(String[] args){
        int[] num = new int[3];
        num[0]=3;
        num[1]=1;
        num[2]=2;
        subsequence(num, 0,new ArrayList<Integer>());
    }
}
