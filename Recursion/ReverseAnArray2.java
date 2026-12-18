//Single pointer
import java.util.*;
public class ReverseAnArray2 {
    static int l=0;
    static void reverse(int[] arr){
       if(l>=arr.length/2){
        System.out.println(Arrays.toString(arr));
        return;
       }
       int temp=arr[l];
       arr[l]=arr[arr.length-l-1];
       arr[arr.length-l-1]=temp;
       l++;
       reverse(arr);
    }
    public static void main(String[] args){
        int[] nums = new int[5];
        System.out.println("Enter the elements:");
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(nums));
        reverse(nums);
        sc.close();
    }
}
