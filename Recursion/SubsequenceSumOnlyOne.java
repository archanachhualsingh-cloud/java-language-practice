import java.util.ArrayList;

public class SubsequenceSumOnlyOne {
    static boolean subseqk(int[] arr, int i,ArrayList<Integer> nums,int sum,int k){
        if(i>=arr.length){
            if(sum==k){
                System.out.println(nums);
                return true;
            }
            else{
                return false;
            }
        }
        nums.add(arr[i]);
        if(subseqk(arr,i+1,nums,sum+arr[i],k)==true){
            return true;
        };
        nums.remove(nums.size()-1);
        if(subseqk(arr,i+1,nums,sum,k)== true){
            return true;
        };
        return false;
    }
    public static void main(String[] args){
        int[] num = new int[4];
        num[0]=1;
        num[1]=2;
        num[2]=3;
        num[3]=1;
        subseqk(num, 0, new ArrayList<Integer>(), 0, 3);
    }
}
