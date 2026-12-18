//Parameterised recursion
//Two pointers
import java.util.Scanner;
public class ReverseAnArray {
    static void reverse(int[] arr, int left,int right){
        if(left>=right){
            System.out.println(java.util.Arrays.toString(arr));
            return;
        }
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        reverse(arr,left+1,right-1);
    }
    public static void main(String[] args){
        int[] nums=new int[5];
        System.out.println("Enter 5 numbers");
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println(java.util.Arrays.toString(nums));
        reverse(nums,0,nums.length-1);
        sc.close();
    }
}
